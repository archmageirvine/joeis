package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222347 Number of (n+3) X 1 arrays of occupancy after each element moves up to +-n places including 0.
 * @author Gregory Morse
 */
public class A222347 extends LambdaSequence {

  /** Construct the sequence. */
  public A222347() {
    super(1, n -> new A222345().matrixElement(3, n));
  }
}
