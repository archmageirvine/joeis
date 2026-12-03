package irvine.oeis.a355;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.a353.A353380;

/**
 * A355685 Dirichlet inverse of A353380.
 * @author Gregory Morse
 */
public class A355685 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A355685() {
    super(new A353380());
  }
}
