package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.lattice.Lattices;
import irvine.oeis.GreedySpiralWalk;

/**
 * A336092 Squares visited by a chess king moving on a square-spiral numbered board where the king moves to the adjacent unvisited square containing the spiral number with the fewest divisors. In case of a tie it chooses the square with the largest spiral number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A336092 extends GreedySpiralWalk {

  /** Construct the sequence. */
  public A336092() {
    super(Lattices.Z2Q, false, (p, n) -> (Functions.SIGMA0.l(n) << 32) - n);
  }
}
