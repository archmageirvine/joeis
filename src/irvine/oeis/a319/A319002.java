package irvine.oeis.a319;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319002 Number of ordered factorizations of n where the sequence of GCDs of prime indices (A289508) of the factors is weakly increasing.
 * @author Gregory Morse
 */
public class A319002 extends LambdaSequence {

  /** Construct the sequence. */
  public A319002() {
    super(1, n -> FactorizationProfile.ordered(Z.valueOf(n), d -> new PrimeIndexPartition(d).gcd(0)));
  }
}
