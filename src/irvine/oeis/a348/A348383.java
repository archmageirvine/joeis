package irvine.oeis.a348;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348383 Number of factorizations of n that are either separable (have an anti-run permutation) or are a twin (x*x).
 * @author Gregory Morse
 */
public class A348383 extends LambdaSequence {

  /** Construct the sequence. */
  public A348383() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.TWIN_OR_SEPARABLE));
  }
}
