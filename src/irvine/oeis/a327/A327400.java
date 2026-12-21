package irvine.oeis.a327;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327400 Number of factorizations of n that are constant or whose factors are relatively prime.
 * @author Gregory Morse
 */
public class A327400 extends LambdaSequence {

  /** Construct the sequence. */
  public A327400() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.CONSTANT_OR_COPRIME));
  }
}
