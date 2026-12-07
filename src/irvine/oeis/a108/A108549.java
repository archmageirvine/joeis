package irvine.oeis.a108;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A108549 Fixed points for A108548.
 * @author Gregory Morse
 */
public class A108549 extends FilterSequence {

  /** Construct the sequence. */
  public A108549() {
    this(new A108548());
  }

  private A108549(final A108548 seq) {
    super(1, new A000027(), k -> seq.a(k).equals(k));
  }
}
