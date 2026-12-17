package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188360 Number of arrangements of 5 numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188360 extends LambdaSequence {

  /** Construct the sequence. */
  public A188360() {
    super(1, n -> new A188358().matrixElement(4, n));
  }
}
