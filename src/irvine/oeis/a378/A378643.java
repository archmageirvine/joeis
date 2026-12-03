package irvine.oeis.a378;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.a103.A103977;

/**
 * A378643 Dirichlet inverse of A103977.
 * @author Gregory Morse
 */
public class A378643 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A378643() {
    super(new A103977());
  }
}
