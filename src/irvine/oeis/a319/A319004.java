package irvine.oeis.a319;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319004 Number of ordered factorizations of n where the sequence of LCMs of the prime indices (A290103) of each factor is weakly increasing.
 * @author Gregory Morse
 */
public class A319004 extends LambdaSequence {

  /** Construct the sequence. */
  public A319004() {
    super(1, n -> FactorizationProfile.ordered(Z.valueOf(n), d -> {
      Z lcm = Z.ONE;
      for (final Z p : Jaguar.factor(d).toZArray()) {
        lcm = lcm.lcm(Functions.PRIME_PI.z(p));
      }
      return lcm;
    }));
  }
}
