package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222554 Number of (n+7)X1 arrays of occupancy after each element moves up to +-7 places but not 0.
 * @author Gregory Morse
 */
public class A222554 extends LambdaSequence {

  /** Construct the sequence. */
  public A222554() {
    super(1, n -> new A222555().matrixElement(n, 7));
  }
}
