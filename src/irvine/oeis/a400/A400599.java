package irvine.oeis.a400;

import irvine.math.function.Functions;
import irvine.math.lattice.Lattices;
import irvine.oeis.GreedySpiralWalk;

/**
 * A400599 Squares visited by a chess king moving on the square spiral, always moving to an adjacent unvisited square whose number has the smallest product of digits; ties are resolved by choosing the lowest number.
 * @author Sean A. Irvine
 */
public class A400599 extends GreedySpiralWalk {

  /** Construct the sequence. */
  public A400599() {
    super(Lattices.Z2Q, false, (p, n) -> Functions.DIGIT_PRODUCT.l(n));
  }
}
