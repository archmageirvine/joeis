package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A249947 Number of available orbitals at increasing subshells in multi-electron atoms.
 * @author Georg Fischer, Gregory Morse
 */
public class A249947 extends FiniteSequence {

  /** Construct the sequence. */
  public A249947() {
    super(1, FINITE, new Z[0]);
    // Madelung order by n + l, then n, through 7p.
    for (int sum = 1; sum <= 8; ++sum) {
      for (int n = sum / 2 + 1; n <= Math.min(7, sum); ++n) {
        add(Z.valueOf(2L * (sum - n) + 1));
      }
    }
  }
}
