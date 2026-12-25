package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryConvolutionRatio;

/**
 * A296222 Decimal expansion of the limiting ratio of terms in A296221.
 * @author Gregory Morse
 */
public class A296222 extends ComplementaryConvolutionRatio {
  /** Construct the sequence. */
  public A296222() {
    super(1, 3, 2, 0, 1, 0);
  }
}
