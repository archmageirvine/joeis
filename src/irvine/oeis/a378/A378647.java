package irvine.oeis.a378;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a074.A074206;
import irvine.oeis.a103.A103977;

/**
 * A378647 Dirichlet convolution of A074206 and A103977, where A074206 is the number of ordered factorizations of n, and A103977 is the Zumkeller deficiency of n.
 * and A103977 is the Zumkeller deficiency of n.
 * @author Gregory Morse
 */
public class A378647 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A378647() {
    super(new A074206(), 0, new A103977(), 1);
  }
}
