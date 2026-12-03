package irvine.oeis.a353;

import irvine.oeis.DirichletInverseSequence;
import irvine.oeis.PrependSequence;

/**
 * A353468 Dirichlet inverse of A353467.
 * @author Gregory Morse
 */
public class A353468 extends DirichletInverseSequence {

  /** Construct the sequence. */
  public A353468() {
    super(new PrependSequence(0, new A353467(), new long[0]));
  }
}
