package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188353 Number of arrangements of n+1 numbers x(i) in -4..4 with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188353 extends LambdaSequence {

  /** Construct the sequence. */
  public A188353() {
    super(1, new A188358().fixedBound(4));
  }
}
