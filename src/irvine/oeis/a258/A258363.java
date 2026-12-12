package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258363 Sum over all partitions lambda of n into 8 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258363 extends LambdaSequence {

  /** Construct the sequence. */
  public A258363() {
    this(new A258323(8));
  }

  private A258363(final A258323 triangle) {
    super(36, n -> triangle.a(n, 8));
  }
}
