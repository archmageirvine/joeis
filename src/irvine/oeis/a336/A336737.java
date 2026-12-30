package irvine.oeis.a336;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336737 Number of factorizations of n whose factors have pairwise intersecting prime signatures.
 * @author Gregory Morse
 */
public class A336737 extends LambdaSequence {

  /** Construct the sequence. */
  public A336737() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.INTERSECTING_SIGNATURES));
  }
}
