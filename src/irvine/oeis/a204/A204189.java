package irvine.oeis.a204;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A204189 Beno\u00eet Perichon's 26 primes in arithmetic progression.
 * @author Georg Fischer, Gregory Morse
 */
public class A204189 extends FiniteSequence {

  /** Construct the sequence. */
  public A204189() {
    super(1, FINITE, new Z[0]);
    for (int k = 0; k < 26; ++k) {
      add(Z.valueOf(43142746595714191L + 5283234035979900L * k));
    }
  }
}
