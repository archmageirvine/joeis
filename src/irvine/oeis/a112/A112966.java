package irvine.oeis.a112;

import irvine.oeis.ConvolutionSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a001.A001221;
import irvine.oeis.a008.A008683;

/**
 * A112966 Sum(mu(i)*omega(j): i+j=n), with mu=A008683 and omega=A001221.
 * @author Gregory Morse
 */
public class A112966 extends PrependSequence {

  /** Construct the sequence. */
  public A112966() {
    super(1, new ConvolutionSequence(2, new A008683(), new A001221()), 0);
  }
}
