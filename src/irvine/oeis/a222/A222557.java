package irvine.oeis.a222;

import irvine.oeis.LambdaSequence;

/**
 * A222557 Number of (n+3)X1 arrays of occupancy after each element moves up to +-n places but not 0.
 * @author Gregory Morse
 */
public class A222557 extends LambdaSequence {

  /** Construct the sequence. */
  public A222557() {
    super(1, n -> new A222555().matrixElement(3, n));
  }
}
