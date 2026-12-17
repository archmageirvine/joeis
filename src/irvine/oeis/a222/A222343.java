package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222343 Number of (n+6)X1 arrays of occupancy after each element moves up to +-6 places including 0.
 * @author Gregory Morse
 */
public class A222343 extends LambdaSequence {

  /** Construct the sequence. */
  public A222343() {
    super(1, n -> new A222345().matrixElement(n, 6));
  }
}
