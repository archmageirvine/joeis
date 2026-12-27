package irvine.oeis.a107;

import irvine.oeis.ConvolutionSequence;

/**
 * A107593 Self-convolution of A107592.
 * @author Gregory Morse
 */
public class A107593 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A107593() {
    super(0, new A107592());
  }
}
