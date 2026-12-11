package irvine.oeis.a321;

import irvine.oeis.LambdaSequence;
import irvine.oeis.a258.A258323;

/**
 * A321267 Sum over all partitions lambda of n^2 into n distinct parts of Product_{i:lambda} prime(i).
 * @author Gregory Morse
 */
public class A321267 extends LambdaSequence {

  /** Construct the sequence. */
  public A321267() {
    this(new A258323());
  }

  private A321267(final A258323 triangle) {
    super(0, n -> triangle.a(Math.multiplyExact(n, n), n));
  }
}
