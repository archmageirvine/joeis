package irvine.oeis.a192;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.a190.A190862;

/**
 * A192619 G.f. satisfies: A(x) = Product_{n&gt;=1} (1 + x^n*A(x)^(1/2))^2/(1 - x^n*A(x)^(1/2))^2.
 * @author Gregory Morse
 */
public class A192619 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A192619() {
    super(0, new A190862());
  }
}
