package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340853 Number of factorizations of n such that every factor is a multiple of the number of factors.
 * @author Gregory Morse
 */
public class A340853 extends LambdaSequence {

  /** Construct the sequence. */
  public A340853() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.MULTIPLES_OF_LENGTH));
  }
}
