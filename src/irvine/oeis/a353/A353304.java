package irvine.oeis.a353;

import irvine.oeis.CachedSequence;

/**
 * A353304 Number of factorizations of n^2 into factors k &gt; 1 for which A156552(k) is a multiple of three.
 * @author Gregory Morse
 */
public class A353304 extends CachedSequence {

  /** Construct the sequence. */
  public A353304() {
    this(new A353303());
  }

  private A353304(final A353303 count) {
    super(1, n -> count.a(n.square()));
  }
}
