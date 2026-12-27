package irvine.oeis.a336;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A336220 Perfect powers which are totients of factorials.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A336220 extends FiniteSequence {

  /** Construct the sequence. */
  public A336220() {
    super(1, FINITE, new int[0]);
    // Saunders, Theorem 2: the factorial index cannot exceed 61.
    add(Z.ONE); // phi(1!) = phi(2!) = 1
    for (int n = 3; n <= 61; ++n) {
      final Z phi = Functions.PHI.z(Functions.FACTORIAL.z(n));
      if (phi.isPower() != null) {
        add(phi);
      }
    }
  }
}
