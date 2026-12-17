package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222346 Number of (n+2) X 1 arrays of occupancy after each element moves up to +-n places including 0.
 * @author Gregory Morse
 */
public class A222346 extends LambdaSequence {

  /** Construct the sequence. */
  public A222346() {
    super(1, n -> new A222345().matrixElement(2, n));
  }
}
