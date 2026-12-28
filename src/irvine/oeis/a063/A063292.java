package irvine.oeis.a063;
// manually: 2026-12-23; not conjectural cf. RJM

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A063292 Dimension of the space of weight n cuspidal newforms for Gamma_1( 19 ).
 * @author Georg Fischer
 */
public class A063292 extends GeneratingFunctionSequence {


  /** Construct the sequence. */
  public A063292() {
    super(2, new long[] {0, 0, -1, 7, 21, 36, 52, 59, 61, 53, 39, 24, 8, -1},
      new long[] {1, 0, 0, 0, -1, 0, -1, 0, 0, 0, 1});
  }
}
