package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258359 Sum over all partitions lambda of n into 4 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258359 extends LambdaSequence {

  /** Construct the sequence. */
  public A258359() {
    this(new A258323(4));
  }

  private A258359(final A258323 triangle) {
    super(10, n -> triangle.a(n, 4));
  }
}
