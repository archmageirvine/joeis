package irvine.oeis.a220;

import irvine.oeis.LambdaSequence;

/**
 * A220704 Number of ways to reciprocally link elements of an n X n array either to themselves or to exactly two horizontal and antidiagonal neighbors, without consecutive collinear links.
 * @author Gregory Morse
 */
public class A220704 extends LambdaSequence {

  /** Construct the sequence. */
  public A220704() {
    super(1, n -> new A220708().matrixElement(n, n));
  }
}
