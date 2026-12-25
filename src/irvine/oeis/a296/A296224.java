package irvine.oeis.a296;

import irvine.oeis.cons.ComplementaryConvolutionRatio;

/**
 * A296224 Decimal expansion of the limiting ratio of terms in A296223.
 * @author Gregory Morse
 */
public class A296224 extends ComplementaryConvolutionRatio {
  /** Construct the sequence. */
  public A296224() {
    super(1, 3, 2, 0, -1, 0);
  }
}
