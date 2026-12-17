package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188349 Number of arrangements of n+1 numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188349 extends LambdaSequence {

  /** Construct the sequence. */
  public A188349() {
    super(1, n -> new A188358().matrixElement(n, n));
  }
}
