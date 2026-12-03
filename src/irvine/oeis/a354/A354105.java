package irvine.oeis.a354;

import irvine.oeis.DirichletInverseSumSequence;

/**
 * A354105 Sum of A354102 and its Dirichlet inverse.
 * @author Gregory Morse
 */
public class A354105 extends DirichletInverseSumSequence {

  /** Construct the sequence. */
  public A354105() {
    super(new A354102());
  }
}
