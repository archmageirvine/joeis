package irvine.oeis.a356;

import irvine.oeis.CachedSequence;
import irvine.oeis.a000.A000265;
import irvine.oeis.a161.A161942;

/**
 * A356306 The nearest common ancestor of A000265(n) and gcd(A000265(n), sigma(n)) in the A253563-tree.
 * @author Gregory Morse
 */
public class A356306 extends CachedSequence {

  /** Construct the sequence. */
  public A356306() {
    this(new A356300(), new A000265(), new A161942());
  }

  private A356306(final A356300 tree, final A000265 odd, final A161942 oddSigma) {
    super(1, n -> tree.ancestor(odd.a(n), odd.a(n).gcd(oddSigma.a(n))));
  }
}
