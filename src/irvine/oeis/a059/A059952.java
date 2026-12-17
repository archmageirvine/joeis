package irvine.oeis.a059;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A059952 Ordering of a deck of 52 cards after an in-shuffle.
 * @author Georg Fischer, Gregory Morse
 */
public class A059952 extends FiniteSequence {

  protected A059952(final boolean in) {
    super(1, FINITE, new Z[0]);
    for (int k = 1; k <= 26; ++k) {
      add(Z.valueOf(in ? k + 26 : k));
      add(Z.valueOf(in ? k : k + 26));
    }
  }

  /** Construct the sequence. */
  public A059952() {
    this(true);
  }
}
