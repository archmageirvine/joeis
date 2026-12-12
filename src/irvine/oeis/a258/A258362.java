package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258362 Sum over all partitions lambda of n into 7 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258362 extends LambdaSequence {

  /** Construct the sequence. */
  public A258362() {
    this(new A258323(7));
  }

  private A258362(final A258323 triangle) {
    super(28, n -> triangle.a(n, 7));
  }
}
