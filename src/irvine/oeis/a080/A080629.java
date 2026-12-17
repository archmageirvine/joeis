package irvine.oeis.a080;

import irvine.oeis.games.CubeCornerDistances;

/**
 * A080629 Consider 3 X 3 X 3 Rubik cube, but consider only positions of corners; sequence gives number of positions that are exactly n moves from the start.
 * @author Georg Fischer
 */
public class A080629 extends CubeCornerDistances {

  /** Construct the sequence. */
  public A080629() {
    super(6, 3);
  }
}
