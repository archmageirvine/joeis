package irvine.oeis.a326;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A326334 Number of sortable factorizations of n.
 * @author Gregory Morse
 */
public class A326334 extends LambdaSequence {

  /** Construct the sequence. */
  public A326334() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.SORTABLE));
  }
}
