package irvine.oeis.a378;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a333.A333794;

/**
 * A378524 Dirichlet inverse of A333794.
 * @author Gregory Morse
 */
public class A378524 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A378524() {
    super(new PrependSequence(0, new A333794(), new long[0]));
  }
}
