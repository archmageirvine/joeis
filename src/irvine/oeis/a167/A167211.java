package irvine.oeis.a167;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a002.A002033;

/**
 * A167211 Numbers k such that number of perfect partitions of k-1 divides k.
 * @author Gregory Morse
 */
public class A167211 extends FilterSequence {

  /** Construct the sequence. */
  public A167211() {
    super(1, new A000027(), n -> n.mod(PERFECT.a(n.subtract(1))).isZero());
  }

  private static final A002033 PERFECT = new A002033();
}
