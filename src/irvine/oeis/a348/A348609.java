package irvine.oeis.a348;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A348609 Numbers with a separable factorization without an alternating permutation.
 * @author Gregory Morse
 */
public class A348609 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A348609() {
    super(1, 1, 1, n -> !FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.SEPARABLE_NOT_ALTERNATING).isZero());
  }
}
