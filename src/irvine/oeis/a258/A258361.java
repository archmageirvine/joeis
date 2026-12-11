package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258361 Sum over all partitions lambda of n into 6 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258361 extends LambdaSequence {

  /** Construct the sequence. */
  public A258361() {
    this(new A258323(6));
  }

  private A258361(final A258323 triangle) {
    super(21, n -> triangle.a(n, 6));
  }
}
