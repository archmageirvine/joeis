package irvine.oeis.a366;

import irvine.oeis.DirichletInverseSequence;

/**
 * A366258 Dirichlet inverse of A366283, where A366283(n) = gcd(n, A366275(n)).
 * @author Gregory Morse
 */
public class A366258 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A366258() {
    super(new A366283().skip(1));
  }
}
