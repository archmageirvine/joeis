package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340653 Number of balanced factorizations of n.
 * @author Gregory Morse
 */
public class A340653 extends LambdaSequence {

  /** Construct the sequence. */
  public A340653() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.BALANCED));
  }
}
