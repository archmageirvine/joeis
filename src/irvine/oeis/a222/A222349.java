package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222349 Number of (n+5)X1 arrays of occupancy after each element moves up to +-n places including 0.
 * @author Gregory Morse
 */
public class A222349 extends LambdaSequence {

  /** Construct the sequence. */
  public A222349() {
    super(1, n -> new A222345().matrixElement(5, n));
  }
}
