package irvine.oeis.a323;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323087 Number of strict factorizations of n into factors &gt; 1 such that no factor is a power of any other factor.
 * @author Gregory Morse
 */
public class A323087 extends LambdaSequence {

  /** Construct the sequence. */
  public A323087() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.STRICT_NONPOWER));
  }
}
