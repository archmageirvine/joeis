package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326291 Number of unsortable factorizations of n.
 * @author Gregory Morse
 */
public class A326291 extends LambdaSequence {

  /** Construct the sequence. */
  public A326291() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.UNSORTABLE));
  }
}
