package irvine.oeis.a112;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000005;
import irvine.oeis.a008.A008683;

/**
 * A112963 Sum(mu(i)*tau(j): i+j=n), with mu=A008683 and tau=A000005.
 * @author Gregory Morse
 */
public class A112963 extends PrependSequence {

  /** Construct the sequence. */
  public A112963() {
    super(1, new ConvolutionSequence(2, new A008683(), new A000005()), 0);
  }
}
