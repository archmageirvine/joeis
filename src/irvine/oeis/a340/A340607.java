package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340607 Number of factorizations of n into an odd number of factors &gt; 1, the greatest of which is odd.
 * @author Gregory Morse
 */
public class A340607 extends LambdaSequence {

  /** Construct the sequence. */
  public A340607() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.ODD_MAXIMUM_ODD_LENGTH));
  }
}
