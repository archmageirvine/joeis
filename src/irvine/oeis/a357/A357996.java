package irvine.oeis.a357;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A357996 a(n) is the number of times in the format hh:mm that can be represented in a 7-segment display by using only n segments (version A006942).
 * @author Georg Fischer, Gregory Morse
 */
public class A357996 extends FiniteSequence {

  protected A357996(final A357970 clock) {
    super(8, FINITE, new Z[0]);
    final int[] counts = new int[27];
    for (int k = 0; k < 24 * 60; ++k) {
      ++counts[clock.a(k).intValueExact()];
    }
    for (int k = 8; k < counts.length; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }

  /** Construct the sequence. */
  public A357996() {
    this(new A357970());
  }
}
