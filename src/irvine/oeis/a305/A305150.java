package irvine.oeis.a305;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305150 Number of factorizations of n into distinct, pairwise indivisible factors greater than 1.
 * @author Gregory Morse
 */
public class A305150 extends LambdaSequence {

  /** Construct the sequence. */
  public A305150() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.INDIVISIBLE));
  }
}
