package irvine.oeis.a319;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319058 Number of relatively prime aperiodic factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A319058 extends LambdaSequence {

  /** Construct the sequence. */
  public A319058() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.COPRIME_APERIODIC));
  }
}
