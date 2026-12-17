package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188356 Number of arrangements of n+1 numbers x(i) in -7..7 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188356 extends LambdaSequence {

  /** Construct the sequence. */
  public A188356() {
    super(1, new A188358().fixedBound(7));
  }
}
