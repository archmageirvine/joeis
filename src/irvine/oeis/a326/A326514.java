package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326514 Number of factorizations of n into factors &gt; 1 where each factor has a different number of prime factors counted with multiplicity.
 * @author Gregory Morse
 */
public class A326514 extends LambdaSequence {

  /** Construct the sequence. */
  public A326514() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.DISTINCT_OMEGA));
  }
}
