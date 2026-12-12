package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340599 Number of factorizations of n into factors &gt; 1 with length and greatest factor equal.
 * @author Gregory Morse
 */
public class A340599 extends LambdaSequence {

  /** Construct the sequence. */
  public A340599() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.BALANCED_MAXIMUM));
  }
}
