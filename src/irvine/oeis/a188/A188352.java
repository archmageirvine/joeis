package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188352 Number of arrangements of n+1 numbers x(i) in -3..3 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188352 extends LambdaSequence {

  /** Construct the sequence. */
  public A188352() {
    super(1, new A188358().fixedBound(3));
  }
}
