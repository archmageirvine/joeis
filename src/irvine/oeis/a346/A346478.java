package irvine.oeis.a346;

import irvine.oeis.DirichletInverseSumSequence;

/**
 * A346478 Sum of A346476 and its Dirichlet inverse.
 * @author Gregory Morse
 */
public class A346478 extends DirichletInverseSumSequence {

  /** Construct the sequence. */
  public A346478() {
    super(new A346476());
  }
}
