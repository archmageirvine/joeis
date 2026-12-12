package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258358 Sum over all partitions lambda of n into 3 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258358 extends LambdaSequence {

  /** Construct the sequence. */
  public A258358() {
    this(new A258323(3));
  }

  private A258358(final A258323 triangle) {
    super(6, n -> triangle.a(n, 3));
  }
}
