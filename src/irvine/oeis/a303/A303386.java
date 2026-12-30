package irvine.oeis.a303;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303386 Number of aperiodic factorizations of n &gt; 1.
 * @author Gregory Morse
 */
public class A303386 extends LambdaSequence {

  /** Construct the sequence. */
  public A303386() {
    super(2, n -> FactorizationProfile.count(Z.valueOf(n), Kind.APERIODIC));
  }
}
