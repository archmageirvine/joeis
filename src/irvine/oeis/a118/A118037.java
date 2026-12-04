package irvine.oeis.a118;

import irvine.oeis.InterleaveSequence;

/**
 * A118037 Antidiagonal sums of triangle A118032, where the row sums of the matrix square of A118032 forms a bisection of this sequence.
 * bisection of this sequence.
 * @author Gregory Morse
 */
public class A118037 extends InterleaveSequence {

  /** Construct the sequence. */
  public A118037() {
    super(0, new A118044(), new A118049());
  }
}
