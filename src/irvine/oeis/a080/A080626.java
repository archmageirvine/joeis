package irvine.oeis.a080;

import irvine.oeis.games.RubikDistances;

/**
 * A080626 Consider 3 X 3 X 3 Rubik cube, but only allow the double anti-slice group to act; sequence gives number of positions that are exactly n moves from the start, up to equivalence under the full group of order 48 of the cube.
 * @author Georg Fischer
 */
public class A080626 extends RubikDistances {

  /** Construct the sequence. */
  public A080626() {
    super(true, true, true);
  }
}
