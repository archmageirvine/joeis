package irvine.oeis.a189;

import irvine.oeis.LambdaSequence;

/**
 * A189490 Number of arrangements of n+1 nonzero numbers x(i) in -n..n with the sum of floor(x(i)/x(i+1)) equal to zero.
 * @author Gregory Morse
 */
public class A189490 extends LambdaSequence {

  /** Construct the sequence. */
  public A189490() {
    super(1, n -> new A189498().matrixElement(n, n));
  }
}
