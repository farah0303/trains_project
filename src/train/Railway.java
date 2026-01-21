package train;

/**
 * Représentation d'un circuit constitué d'éléments de voie ferrée : gare ou
 * section de voie
 * 
 * @author Fabien Dagnat <fabien.dagnat@imt-atlantique.fr>
 * @author Philippe Tanguy <philippe.tanguy@imt-atlantique.fr>
 */

import java.util.Arrays;

public class Railway {
	private final Element[] elements;

	public Railway(Element[] elements) {
		if (elements == null)
			throw new NullPointerException();

		this.elements = elements;
		for (Element e : elements)
			e.setRailway(this);
	}


	public synchronized void next(Train train) {
		Position pos = train.getPosition();
		Direction direction = pos.getDirection();

		int index = Arrays.asList(elements).indexOf(pos.getPos());

		if (direction == Direction.LR) {
			if (Arrays.asList(elements).get(index + 1) instanceof Section) {
				Section e_next = (Section) Arrays.asList(elements).get(index + 1);
				Position p_next = new Position(e_next, direction);
				train.setPosition(p_next);

			} else {
				Station e_next = (Station) Arrays.asList(elements).get(index + 1);
				if (index + 1 == elements.length - 1) {
					direction = Direction.RL;
				}
				Position p_next = new Position(e_next, direction);
				train.setPosition(p_next);
			}
		} else if (Arrays.asList(elements).get(index - 1) instanceof Section) {
			Section e_next = (Section) Arrays.asList(elements).get(index - 1);
			Position p_next = new Position(e_next, direction);
			train.setPosition(p_next);

		} else {
			Station e_next = (Station) Arrays.asList(elements).get(index - 1);
			if (index - 1 == 0) {
				direction = Direction.LR;
			}
			Position p_next = new Position(e_next, direction);
			train.setPosition(p_next);
		}
	}

	@Override
	public String toString() {
		StringBuilder result = new StringBuilder();
		boolean first = true;
		for (Element e : this.elements) {
			if (first)
				first = false;
			else
				result.append("--");
			result.append(e);
		}
		return result.toString();
	}
}
