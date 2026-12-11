package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326647 Number of factorizations of n into factors &gt; 1 with integer average and integer geometric mean.
 * @author Gregory Morse
 */
public class A326647 extends LambdaSequence {

  /** Construct the sequence. */
  public A326647() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.TWO_INTEGRAL_MEANS));
  }
}
