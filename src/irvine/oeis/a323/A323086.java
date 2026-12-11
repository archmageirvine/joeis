package irvine.oeis.a323;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323086 Number of factorizations of n into factors &gt; 1 such that no factor is a power of any other (unequal) factor.
 * @author Gregory Morse
 */
public class A323086 extends LambdaSequence {

  /** Construct the sequence. */
  public A323086() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.NONPOWER));
  }
}
