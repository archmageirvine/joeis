package irvine.oeis.a363;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A363265 Number of integer factorizations of n with a unique mode.
 * @author Gregory Morse
 */
public class A363265 extends LambdaSequence {

  /** Construct the sequence. */
  public A363265() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.UNIQUE_MODE));
  }
}
