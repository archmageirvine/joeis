package irvine.oeis.a305;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305149 Number of factorizations of n whose distinct factors are pairwise indivisible and greater than 1.
 * @author Gregory Morse
 */
public class A305149 extends LambdaSequence {

  /** Construct the sequence. */
  public A305149() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.INCOMPARABLE));
  }
}
