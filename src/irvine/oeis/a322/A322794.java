package irvine.oeis.a322;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A322794 Number of factorizations of n into factors &gt; 1 where all factors have the same number of prime factors counted with multiplicity.
 * @author Gregory Morse
 */
public class A322794 extends LambdaSequence {

  /** Construct the sequence. */
  public A322794() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.SAME_OMEGA));
  }
}
