package irvine.oeis.a317;

import irvine.math.function.Functions;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317545 Number of multimin factorizations of n.
 * @author Gregory Morse
 */
public class A317545 extends LambdaSequence {

  /** Construct the sequence. */
  public A317545() {
    super(1, n -> FactorizationProfile.ordered(Z.valueOf(n), Functions.LPF::z));
  }
}
