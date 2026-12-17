package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222553 Number of (n+6)X1 arrays of occupancy after each element moves up to +-6 places but not 0.
 * @author Gregory Morse
 */
public class A222553 extends LambdaSequence {

  /** Construct the sequence. */
  public A222553() {
    super(1, n -> new A222555().matrixElement(n, 6));
  }
}
