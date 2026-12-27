package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A261188 Integers such that no subsequence of decimal representation is divisible by 3.
 * @author Georg Fischer, Gregory Morse
 */
public class A261188 extends FiniteSequence {

  /** Construct the sequence. */
  public A261188() {
    super(1, FINITE, new Z[0]);
    // Three digits already contain a nonempty subsequence summing to 0 modulo 3.
    for (int n = 1; n < 100; ++n) {
      if (n % 3 != 0 && n % 10 % 3 != 0 && (n < 10 || n / 10 % 3 != 0)) {
        add(Z.valueOf(n));
      }
    }
  }
}
