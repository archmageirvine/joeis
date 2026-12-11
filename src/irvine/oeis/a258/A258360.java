package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258360 Sum over all partitions lambda of n into 5 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258360 extends LambdaSequence {

  /** Construct the sequence. */
  public A258360() {
    this(new A258323(5));
  }

  private A258360(final A258323 triangle) {
    super(15, n -> triangle.a(n, 5));
  }
}
