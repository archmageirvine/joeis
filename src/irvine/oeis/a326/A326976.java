package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326976 Number of factorizations of n into factors &gt; 1 such that every prime factor of n is the GCD of some subset of the factors.
 * @author Gregory Morse
 */
public class A326976 extends LambdaSequence {

  /** Construct the sequence. */
  public A326976() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.PRIME_GCD_COVER));
  }
}
