package irvine.oeis.a305;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.a175.A175851;

/**
 * A305805 Dirichlet inverse of A175851.
 * @author Gregory Morse
 */
public class A305805 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A305805() {
    super(new A175851());
  }
}
