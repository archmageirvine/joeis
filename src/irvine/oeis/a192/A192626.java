package irvine.oeis.a192;

import irvine.oeis.ConvolutionSequence;

/**
 * A192626 G.f. satisfies: A(x) = Product_{n&gt;=0} (1 + x*(x+x^2)^n)^2/(1 - x*(x+x^2)^n)^2.
 * @author Gregory Morse
 */
public class A192626 extends ConvolutionSequence {

  /** Construct the sequence. */
  public A192626() {
    super(0, new A192627());
  }
}
