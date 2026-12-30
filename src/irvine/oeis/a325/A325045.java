package irvine.oeis.a325;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325045 Number of factorizations of n whose conjugate as an integer partition has no ones.
 * @author Gregory Morse
 */
public class A325045 extends LambdaSequence {

  /** Construct the sequence. */
  public A325045() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.REPEATED_MAXIMUM));
  }
}
