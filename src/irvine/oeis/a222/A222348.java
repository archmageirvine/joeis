package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222348 Number of (n+4)X1 arrays of occupancy after each element moves up to +-n places including 0.
 * @author Gregory Morse
 */
public class A222348 extends LambdaSequence {

  /** Construct the sequence. */
  public A222348() {
    super(1, n -> new A222345().matrixElement(4, n));
  }
}
