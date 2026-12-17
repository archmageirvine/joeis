package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222344 Number of (n+7)X1 arrays of occupancy after each element moves up to +-7 places including 0.
 * @author Gregory Morse
 */
public class A222344 extends LambdaSequence {

  /** Construct the sequence. */
  public A222344() {
    super(1, n -> new A222345().matrixElement(n, 7));
  }
}
