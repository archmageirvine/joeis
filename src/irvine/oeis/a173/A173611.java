package irvine.oeis.a173;

import irvine.oeis.ConvolutionSequence;

/**
 * A173611 Self-convolution of A173610.
 * @author Gregory Morse
 */
public class A173611 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A173611() {
    super(0, new A173610());
  }
}
