package irvine.oeis.a346;

import irvine.oeis.DirichletInverseSumSequence;
import irvine.oeis.a250.A250469;

/**
 * A346480 Sum of A250469 and its Dirichlet inverse.
 * @author Gregory Morse
 */
public class A346480 extends DirichletInverseSumSequence {

  /** Construct the sequence. */
  public A346480() {
    super(new A250469());
  }
}
