package irvine.oeis.a383;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.a382.A382883;

/**
 * A383210 The Dirichlet inverse of A382883.
 * @author Gregory Morse
 */
public class A383210 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A383210() {
    super(1, new A382883());
  }
}
