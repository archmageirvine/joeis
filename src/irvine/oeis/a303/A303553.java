package irvine.oeis.a303;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303553 Number of periodic factorizations of n &gt; 1 into positive factors greater than 1; a(1) = 1 by convention.
 * @author Gregory Morse
 */
public class A303553 extends LambdaSequence {

  /** Construct the sequence. */
  public A303553() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.PERIODIC));
  }
}
