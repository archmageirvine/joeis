package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340596 Number of co-balanced factorizations of n.
 * @author Gregory Morse
 */
public class A340596 extends LambdaSequence {

  /** Construct the sequence. */
  public A340596() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.CO_BALANCED));
  }
}
