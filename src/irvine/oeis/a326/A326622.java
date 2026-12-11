package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326622 Number of factorizations of n into factors &gt; 1 with integer average.
 * @author Gregory Morse
 */
public class A326622 extends LambdaSequence {

  /** Construct the sequence. */
  public A326622() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.INTEGRAL_MEAN));
  }
}
