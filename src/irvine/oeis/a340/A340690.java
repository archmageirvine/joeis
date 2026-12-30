package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A340690 Numbers with a factorization whose greatest factor is 2^k, where k is the number of factors.
 * @author Gregory Morse
 */
public class A340690 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A340690() {
    super(1, 1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.EXPONENTIAL_MAXIMUM).signum() > 0);
  }
}
