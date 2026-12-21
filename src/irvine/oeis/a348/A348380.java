package irvine.oeis.a348;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348380 Number of factorizations of n without an alternating permutation. Includes all twins (x*x).
 * @author Gregory Morse
 */
public class A348380 extends LambdaSequence {

  /** Construct the sequence. */
  public A348380() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.NOT_ALTERNATING));
  }
}
