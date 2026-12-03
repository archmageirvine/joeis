package irvine.oeis.a353;

import irvine.oeis.DirichletInverseSumSequence;

/**
 * A353336 Sum of A353420 and its Dirichlet inverse.
 * @author Gregory Morse
 */
public class A353336 extends DirichletInverseSumSequence {

  /** Construct the sequence. */
  public A353336() {
    super(new A353420());
  }
}
