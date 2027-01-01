package irvine.oeis.a112;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001222;
import irvine.oeis.a008.A008683;

/**
 * A112968 a(n) = Sum_{i+j=n} mu(i)*Omega(j), with mu=A008683 and Omega=A001222.
 * @author Gregory Morse
 */
public class A112968 extends PrependSequence {

  /** Construct the sequence. */
  public A112968() {
    super(1, new ConvolutionSequence(2, new A008683(), new A001222()), 0);
  }
}
