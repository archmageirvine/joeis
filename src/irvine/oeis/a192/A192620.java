package irvine.oeis.a192;

import irvine.oeis.ConvolutionSequence;

/**
 * A192620 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n*A(x))^2/(1 - x^n*A(x))^2.
 * @author Gregory Morse
 */
public class A192620 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A192620() {
    super(0, new A192621());
  }
}
