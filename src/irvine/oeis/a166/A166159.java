package irvine.oeis.a166;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.a002.A002033;

/**
 * A166159 Numbers k such that phi(k) + number of perfect partitions of (k-1) = k.
 * @author Gregory Morse
 */
public class A166159 extends FilterSequence {

  /** Construct the sequence. */
  public A166159() {
    super(1, new A000027(), n -> Functions.PHI.z(n).add(PERFECT.a(n.subtract(1))).equals(n));
  }

  private static final A002033 PERFECT = new A002033();
}
