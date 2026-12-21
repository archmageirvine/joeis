package irvine.oeis.a335;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A335434 Number of separable factorizations of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A335434 extends LambdaSequence {

  /** Construct the sequence. */
  public A335434() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), FactorizationProfile.Kind.SEPARABLE));
  }
}
