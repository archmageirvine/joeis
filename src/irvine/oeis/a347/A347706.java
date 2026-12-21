package irvine.oeis.a347;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347706 Number of factorizations of n that are not a twin (x*x) nor have an alternating permutation.
 * @author Gregory Morse
 */
public class A347706 extends LambdaSequence {

  /** Construct the sequence. */
  public A347706() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.NEITHER_TWIN_NOR_ALTERNATING));
  }
}
