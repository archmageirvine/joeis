package irvine.oeis.a378;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a191.A191150;

/**
 * A378210 Dirichlet inverse of A191150, hypersigma variant 1.
 * @author Gregory Morse
 */
public class A378210 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A378210() {
    super(new PrependSequence(0, new A191150(), new long[0]));
  }
}
