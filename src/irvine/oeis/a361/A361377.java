package irvine.oeis.a361;

import irvine.math.function.Functions;
import irvine.math.lattice.Lattices;
import irvine.oeis.GreedySpiralWalk;

/**
 * A361377 Squares visited by a knight moving on a spirally numbered board always to the lowest unvisited coprime square.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A361377 extends GreedySpiralWalk {

  /** Construct the sequence. */
  public A361377() {
    super(Lattices.KNIGHT, false, (p, n) -> Functions.GCD.l(p, n) == 1 ? n : Long.MAX_VALUE);
  }
}
