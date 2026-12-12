package irvine.oeis.a258;

import irvine.oeis.LambdaSequence;

/**
 * A258365 Sum over all partitions lambda of n into 10 distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A258365 extends LambdaSequence {

  /** Construct the sequence. */
  public A258365() {
    this(new A258323(10));
  }

  private A258365(final A258323 triangle) {
    super(55, n -> triangle.a(n, 10));
  }
}
