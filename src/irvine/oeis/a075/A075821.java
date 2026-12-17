package irvine.oeis.a075;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A075821 List of possible last two digits (leading zeros omitted) of perfect powers.
 * @author Georg Fischer, Gregory Morse
 */
public class A075821 extends FiniteSequence {

  protected A075821(final boolean present) {
    super(1, FINITE, new Z[0]);
    final boolean[] powers = new boolean[100];
    for (int k = 0; k < 100; ++k) {
      final boolean[] seen = new boolean[100];
      for (int r = k * k % 100; !seen[r]; r = r * k % 100) {
        seen[r] = true;
        powers[r] = true;
      }
    }
    for (int k = 0; k < powers.length; ++k) {
      if (powers[k] == present) {
        add(Z.valueOf(k));
      }
    }
  }

  /** Construct the sequence. */
  public A075821() {
    this(true);
  }
}
