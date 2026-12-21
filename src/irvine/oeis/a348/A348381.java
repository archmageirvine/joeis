package irvine.oeis.a348;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348381 Number of inseparable factorizations of n that are not a twin (x*x).
 * @author Gregory Morse
 */
public class A348381 extends LambdaSequence {

  /** Construct the sequence. */
  public A348381() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.INSEPARABLE_NONTWIN));
  }
}
