package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326516 Number of factorizations of n into factors &gt; 1 where each factor has a different average of prime indices.
 * @author Gregory Morse
 */
public class A326516 extends LambdaSequence {

  /** Construct the sequence. */
  public A326516() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.DISTINCT_INDEX_MEAN));
  }
}
