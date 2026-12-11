package irvine.oeis.a321;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321469 Number of factorizations of n into factors &gt; 1 with different sums of prime indices. Number of multiset partitions of the multiset of prime indices of n with distinct block-sums.
 * @author Gregory Morse
 */
public class A321469 extends LambdaSequence {

  /** Construct the sequence. */
  public A321469() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.DISTINCT_WEIGHT));
  }
}
