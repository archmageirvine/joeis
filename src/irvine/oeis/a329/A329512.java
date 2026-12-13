package irvine.oeis.a329;

import irvine.oeis.HoneycombCylinderCoordination;

/**
 * A329512 Array read by upward antidiagonals: row n = coordination sequence for cylinder formed by rolling up a strip of width 2*n hexagons cut from the hexagonal grid by cuts perpendicular to grid lines.
 * @author Gregory Morse
 */
public class A329512 extends HoneycombCylinderCoordination {

  /** Construct the sequence. */
  public A329512() {
    super(1, 1, 1, 1, 0);
  }
}
