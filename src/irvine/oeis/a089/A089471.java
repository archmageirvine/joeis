package irvine.oeis.a089;

import irvine.oeis.ConvolutionSequence;

/**
 * A089471 Equals the self-convolution of A089470 and also the hyperbinomial transform of A089470.
 * @author Gregory Morse
 */
public class A089471 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A089471() {
    super(new A089470());
  }
}
