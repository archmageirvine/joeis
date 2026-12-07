package irvine.oeis.a366;

import irvine.oeis.DirichletInverseSequence;

/**
 * A366390 Dirichlet inverse of A366389.
 * @author Gregory Morse
 */
public class A366390 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A366390() {
    super(new A366389().skip(1));
  }
}
