package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340655 Number of twice-balanced factorizations of n.
 * @author Gregory Morse
 */
public class A340655 extends LambdaSequence {

  /** Construct the sequence. */
  public A340655() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.TWICE_BALANCED));
  }
}
