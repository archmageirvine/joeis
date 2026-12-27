package irvine.oeis.a073;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A073456 Numbers n such that phi(n) = pi(n)+1.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A073456 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param delta required difference between phi and pi, either 1 or -1
   */
  protected A073456(final int delta) {
    super(1, FINITE, new Z[0]);
    // For r = omega(n), we need at most r composites below n coprime to n.
    // For n > 23^2 and r <= 4, five prime squares alone rule this out.
    // For r >= 5, p(2r)^2 < p(1)...p(r) by direct check at 5, 6, then
    // Bertrand's postulate. Thus at least r(r+1)/2 products are coprime to n.
    for (int n = 1; n <= 23 * 23; ++n) {
      if (Functions.PHI.i(n) == Functions.PRIME_PI.i(n) + delta) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A073456() {
    this(1);
  }
}
