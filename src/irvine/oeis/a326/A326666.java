package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A326666 Numbers k such that there exists a factorization of k into factors &gt; 1 whose mean is not an integer but whose geometric mean is an integer.
 * @author Gregory Morse
 */
public class A326666 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A326666() {
    super(1, 2, n -> !FactorizationProfile.count(Z.valueOf(n), Kind.ONLY_GEOMETRIC_MEAN).isZero());
  }
}
