package irvine.oeis.a306;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A306244 Domination number of the n-Menger sponge graph.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A306244 extends LambdaSequence {

  /** Construct the sequence. */
  public A306244() {
    // In each order-1 block choose the four corners with an even number of
    // high coordinates. For n >= 2 only four outer corners remain uncovered.
    // A lower bound follows by weighting local edge midpoints by 5 (1 on
    // outer edges), outer corners by 12, other corners on outer edges by 2
    // and all other vertices by 0. Every closed neighborhood weighs at most
    // 15 and the total is 60 * 20^(n-1) + 48.
    super(1, n -> n == 1 ? Z.SIX : Z.valueOf(20).pow(n - 1).add(1).multiply(4));
  }
}
