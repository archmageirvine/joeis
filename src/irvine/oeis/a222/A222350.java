package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222350 Number of (n+6)X1 arrays of occupancy after each element moves up to +-n places including 0.
 * @author Gregory Morse
 */
public class A222350 extends LambdaSequence {

  /** Construct the sequence. */
  public A222350() {
    super(1, n -> new A222345().matrixElement(6, n));
  }
}
