package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorPairFunctions;

/**
 * A343650 a(n) is the number of divisors d of n such that the product d * (n/d) can be computed without carries in binary.
 * @author Gregory Morse
 */
public class A343650 extends LambdaSequence {

  /** Construct the sequence. */
  public A343650() {
    super(1, n -> Z.valueOf(DivisorPairFunctions.carryFree(n, Jaguar.factor(n).divisors()).size()));
  }
}
