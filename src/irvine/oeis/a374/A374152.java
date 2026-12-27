package irvine.oeis.a374;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A374152 Number of divisors d of n such that d^(n/d) == d (mod (d + n/d)).
 * @author Gregory Morse
 */
public class A374152 extends LambdaSequence {

  /** Construct the sequence. */
  public A374152() {
    super(1, n -> Z.valueOf(DivisorPairFunctions.congruences(n, false)));
  }
}
