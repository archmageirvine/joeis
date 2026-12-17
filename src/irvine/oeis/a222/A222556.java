package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222556 Number of (n+2)X1 arrays of occupancy after each element moves up to +-n places but not 0.
 * @author Gregory Morse
 */
public class A222556 extends LambdaSequence {

  /** Construct the sequence. */
  public A222556() {
    super(1, n -> new A222555().matrixElement(2, n));
  }
}
