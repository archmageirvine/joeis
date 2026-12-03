package irvine.oeis.a356;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.PrependSequence;

/**
 * A356154 Dirichlet inverse of A356153.
 * @author Gregory Morse
 */
public class A356154 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A356154() {
    super(new PrependSequence(0, new A356153(), new long[0]));
  }
}
