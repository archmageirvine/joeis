package irvine.oeis.a320;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.a322.A322437;

/**
 * A320632 Numbers k such that there exists a pair of factorizations of k into factors &gt; 1 where no factor of one divides any factor of the other.
 * @author Gregory Morse
 */
public class A320632 extends FilterNumberSequence {

  private A320632(final A322437 pairs) {
    super(1, 1, n -> !pairs.a(n).isZero());
  }

  /** Construct the sequence. */
  public A320632() {
    this(new A322437());
  }
}
