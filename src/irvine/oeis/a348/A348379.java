package irvine.oeis.a348;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348379 Number of factorizations of n with an alternating permutation.
 * @author Gregory Morse
 */
public class A348379 extends LambdaSequence {

  /** Construct the sequence. */
  public A348379() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.ALTERNATING));
  }
}
