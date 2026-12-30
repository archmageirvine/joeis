package irvine.oeis.a192;

import irvine.oeis.ConvolutionSequence;

/**
 * A192622 G.f. satisfies: A(x) = Product_{n&gt;=0} (1 + x^(n+1)*A(x)^n)^2/(1 - x^(n+1)*A(x)^n)^2.
 * @author Gregory Morse
 */
public class A192622 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A192622() {
    super(0, new A192623());
  }
}
