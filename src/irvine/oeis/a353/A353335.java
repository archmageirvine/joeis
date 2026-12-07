package irvine.oeis.a353;

import irvine.oeis.DirichletInverseSequence;

/**
 * A353335 Dirichlet inverse of A353420.
 * @author Gregory Morse
 */
public class A353335 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A353335() {
    super(new A353420());
  }
}
