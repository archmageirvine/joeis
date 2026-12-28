package irvine.oeis.a063;
// manually: 2026-12-23; not conjectural cf. RJM

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A063081 Dimension of the space of weight 2n cusp forms for Gamma_0( 13 ).
 * @author Georg Fischer
 */
public class A063081 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A063081() {
    super(1, "[0,0,3,5,4,1,1]", "[1,0,-1,-1,0,1]");
  }
}
