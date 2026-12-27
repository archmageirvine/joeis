package irvine.oeis.a373;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A373898 Number of divisors d of n such that (n/d)^d == d (mod (n/d + d)).
 * @author Gregory Morse
 */
public class A373898 extends LambdaSequence {

  /** Construct the sequence. */
  public A373898() {
    super(1, n -> Z.valueOf(DivisorPairFunctions.congruences(n, true)));
  }
}
