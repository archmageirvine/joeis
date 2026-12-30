package irvine.oeis.a305;

import irvine.math.partition.FactorizationProfile;
import irvine.math.partition.FactorizationProfile.Kind;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A305193 Number of connected factorizations of n.
 * @author Gregory Morse
 */
public class A305193 extends LambdaSequence {

  /** Construct the sequence. */
  public A305193() {
    super(1, n -> FactorizationProfile.count(Z.valueOf(n), Kind.CONNECTED));
  }
}
