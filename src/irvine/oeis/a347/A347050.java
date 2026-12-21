package irvine.oeis.a347;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347050 Number of factorizations of n that are a twin (x*x) or have an alternating permutation.
 * @author Gregory Morse
 */
public class A347050 extends LambdaSequence {

  /** Construct the sequence. */
  public A347050() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.TWIN_OR_ALTERNATING));
  }
}
