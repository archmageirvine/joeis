package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258364 Sum over all partitions lambda of n into 9 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258364 extends LambdaSequence {

  /** Construct the sequence. */
  public A258364() {
    this(new A258323(9));
  }

  private A258364(final A258323 triangle) {
    super(45, n -> triangle.a(n, 9));
  }
}
