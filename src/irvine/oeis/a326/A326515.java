package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326515 Number of factorizations of n into factors &gt; 1 where every factor has the same average of prime indices.
 * @author Gregory Morse
 */
public class A326515 extends LambdaSequence {

  /** Construct the sequence. */
  public A326515() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.SAME_INDEX_MEAN));
  }
}
