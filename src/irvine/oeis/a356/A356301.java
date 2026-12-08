package irvine.oeis.a356;

import irvine.oeis.CachedSequence;
import irvine.oeis.a000.A000265;
import irvine.oeis.a161.A161942;

/**
 * A356301 The nearest common ancestor of A000265(sigma(n)) and A000265(n) in the tree depicted in A253563.
 * @author Gregory Morse
 */
public class A356301 extends CachedSequence {

  /** Construct the sequence. */
  public A356301() {
    this(new A356300(), new A000265(), new A161942());
  }

  private A356301(final A356300 tree, final A000265 odd, final A161942 oddSigma) {
    super(1, n -> tree.ancestor(odd.a(n), oddSigma.a(n)));
  }
}
