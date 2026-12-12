package irvine.oeis.a319;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A319269 Number of uniform factorizations of n into factors &gt; 1, where a factorization is uniform if all factors appear with the same multiplicity.
 * @author Gregory Morse
 */
public class A319269 extends LambdaSequence {

  /** Construct the sequence. */
  public A319269() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.UNIFORM));
  }
}
