package irvine.oeis.a349;

import irvine.oeis.DirichletConvolutionSequence;
import irvine.oeis.a064.A064664;

/**
 * A349614 Dirichlet convolution of A064664 (the inverse permutation of EKG-permutation, A064413) with the Dirichlet inverse of A064413.
 * inverse of A064413.
 * @author Gregory Morse
 */
public class A349614 extends DirichletConvolutionSequence {

  /** Construct the sequence. */
  public A349614() {
    super(new A064664(), 1, new A349400(), 1);
  }
}
