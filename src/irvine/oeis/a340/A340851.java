package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340851 Number of factorizations of n such that every factor is a divisor of the number of factors.
 * @author Gregory Morse
 */
public class A340851 extends LambdaSequence {

  /** Construct the sequence. */
  public A340851() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.DIVIDE_LENGTH));
  }
}
