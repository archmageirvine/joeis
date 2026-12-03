package irvine.oeis.a108;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A108547 Fixed points for prime number permutation A108546.
 * @author Gregory Morse
 */
public class A108547 extends FilterSequence {

  /** Construct the sequence. */
  public A108547() {
    this(new A108548());
  }

  private A108547(final A108548 seq) {
    super(1, new A000040(), k -> seq.a(k).equals(k));
  }
}
