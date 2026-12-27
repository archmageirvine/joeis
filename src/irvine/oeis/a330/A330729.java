package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A330729 Numbers k that are divisible by all integers less than or equal to the cube root of k.
 * @author Georg Fischer, Gregory Morse
 */
public class A330729 extends FiniteSequence {

  /** Construct the sequence. */
  public A330729() {
    super(1, FINITE, new Z[0]);
    // For r >= 13, lcm(1,...,r) >= 2^(r-1) > (r+1)^3.
    long lcm = 1;
    for (int r = 1; r < 13; ++r) {
      lcm = Functions.LCM.l(lcm, r);
      for (long k = ((r * r * r + lcm - 1) / lcm) * lcm; k < (r + 1) * (r + 1) * (r + 1); k += lcm) {
        add(Z.valueOf(k));
      }
    }
  }
}
