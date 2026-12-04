package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a067.A067824;
import irvine.oeis.a103.A103977;

/**
 * A378648 Dirichlet convolution of A067824 and A103977, where A067824 is the number of strict chains of divisors starting with n, and A103977 is the Zumkeller deficiency of n.
 * starting with n, and A103977 is the Zumkeller deficiency of n.
 * @author Gregory Morse
 */
public class A378648 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378648() {
    super(new A067824(), 1, new A103977(), 1);
  }
}
