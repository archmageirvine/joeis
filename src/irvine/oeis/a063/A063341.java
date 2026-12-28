package irvine.oeis.a063;
// manually: 2026-12-23; not conjectural cf. RJM

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A063341 Dimension of the space of weight n cuspidal newforms for Gamma_1( 68 ).
 * @author Georg Fischer
 */
public class A063341 extends GeneratingFunctionSequence {


  /** Construct the sequence. */
  public A063341() {
    super(2, new long[] {0, 0, -1, 68, 152, 236, 319, 334, 333, 268, 180, 100, 13},
      new long[] {1, 0, 0, 0, -1, 0, -1, 0, 0, 0, 1});
  }
}
