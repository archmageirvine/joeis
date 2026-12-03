package irvine.oeis.a346;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.a342.A342920;

/**
 * A346104 Dirichlet inverse of A342920.
 * @author Gregory Morse
 */
public class A346104 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A346104() {
    super(new A342920());
  }
}
