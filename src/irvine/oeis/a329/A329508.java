package irvine.oeis.a329;

import irvine.oeis.HoneycombCylinderCoordination;

/**
 * A329508 Array read by upward antidiagonals: row n = coordination sequence for cylinder formed by rolling up a strip of width n hexagons cut from the hexagonal grid by cuts parallel to grid lines.
 * @author Gregory Morse
 */
public class A329508 extends HoneycombCylinderCoordination {

  /** Construct the sequence. */
  public A329508() {
    super(1, 1, 1, 0, 0);
  }
}
