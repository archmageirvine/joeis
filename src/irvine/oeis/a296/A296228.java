package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryConvolutionRatio;

/**
 * A296228 Decimal expansion of the limiting ratio of terms in A296227.
 * @author Gregory Morse
 */
public class A296228 extends ComplementaryConvolutionRatio {
  /** Construct the sequence. */
  public A296228() {
    super(1, 2, 3, 0, 0, -1);
  }
}
