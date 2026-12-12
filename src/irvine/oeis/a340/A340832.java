package irvine.oeis.a340;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A340832 Number of factorizations of n into factors &gt; 1 with odd least factor.
 * @author Gregory Morse
 */
public class A340832 extends LambdaSequence {

  /** Construct the sequence. */
  public A340832() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.ODD_MINIMUM));
  }
}
