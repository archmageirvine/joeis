package irvine.oeis.a329;

import irvine.oeis.HoneycombCylinderCoordination;

/**
 * A329515 Array read by upward antidiagonals: row n = coordination sequence for cylinder formed by rolling up a strip of width 2*n+1 hexagons cut from the hexagonal grid by cuts perpendicular to grid lines.
 * @author Gregory Morse
 */
public class A329515 extends HoneycombCylinderCoordination {

  /** Construct the sequence. */
  public A329515() {
    super(0, 0, 1, 1, 1);
  }
}
