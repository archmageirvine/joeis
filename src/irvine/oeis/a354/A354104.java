package irvine.oeis.a354;

import irvine.oeis.DirichletInverseSequence;

/**
 * A354104 Dirichlet inverse of A354102.
 * @author Gregory Morse
 */
public class A354104 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A354104() {
    super(new A354102());
  }
}
