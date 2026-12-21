package irvine.oeis.a327;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A327658 Number of factorizations of n that are empty or whose factors have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A327658 extends LambdaSequence {

  /** Construct the sequence. */
  public A327658() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.COMMON_DIVISOR));
  }
}
