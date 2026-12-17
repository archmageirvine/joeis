package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188354 Number of arrangements of n+1 numbers x(i) in -5..5 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188354 extends LambdaSequence {

  /** Construct the sequence. */
  public A188354() {
    super(1, new A188358().fixedBound(5));
  }
}
