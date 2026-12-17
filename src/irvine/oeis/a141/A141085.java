package irvine.oeis.a141;

import irvine.oeis.FiniteSequence;
import irvine.oeis.ReedMullerWeights;

/**
 * A141085 Weight distribution of [256,37,64] Reed-Muller (or RM) code.
 * @author Georg Fischer, Gregory Morse
 */
public class A141085 extends FiniteSequence {

  protected A141085(final int m) {
    super(ReedMullerWeights.secondOrder(m));
  }

  /** Construct the sequence. */
  public A141085() {
    this(8);
  }
}
