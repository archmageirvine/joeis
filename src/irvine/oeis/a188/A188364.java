package irvine.oeis.a188;

import irvine.oeis.LambdaSequence;

/**
 * A188364 Number of arrangements of 9 numbers x(i) in -n..n with the sum of x(i)*x(i+1) equal to zero.
 * @author Gregory Morse
 */
public class A188364 extends LambdaSequence {

  /** Construct the sequence. */
  public A188364() {
    super(1, n -> new A188358().matrixElement(8, n));
  }
}
