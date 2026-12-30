package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340654 Number of cross-balanced factorizations of n.
 * @author Gregory Morse
 */
public class A340654 extends LambdaSequence {

  /** Construct the sequence. */
  public A340654() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.CROSS_BALANCED));
  }
}
