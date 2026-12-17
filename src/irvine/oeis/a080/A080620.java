package irvine.oeis.a080;

import irvine.oeis.games.RubikDistances;

/**
 * A080620 Consider 3 X 3 X 3 Rubik cube, but only allow the anti-slice group to act; sequence gives number of positions that are exactly n moves from the start.
 * @author Georg Fischer
 */
public class A080620 extends RubikDistances {

  /** Construct the sequence. */
  public A080620() {
    super(true, false, false);
  }
}
