package irvine.oeis.a336;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A336736 Number of factorizations of n whose distinct factors have disjoint prime signatures.
 * @author Gregory Morse
 */
public class A336736 extends LambdaSequence {

  /** Construct the sequence. */
  public A336736() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.DISJOINT_SIGNATURES));
  }
}
