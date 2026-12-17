package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189499 Number of arrangements of 3 nonzero numbers x(i) in -n..n with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189499 extends LambdaSequence {

  /** Construct the sequence. */
  public A189499() {
    super(1, n -> new A189498().matrixElement(2, n));
  }
}
