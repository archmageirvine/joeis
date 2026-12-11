package irvine.oeis.a387;

import irvine.factor.factor.Jaguar;
import irvine.math.partition.PrimeIndexPartition;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A387579 Number of not necessarily distinct prime factors (bigomega) of the greatest common divisor of the prime indices of n.
 * @author Gregory Morse
 */
public class A387579 extends LambdaSequence {

  /** Construct the sequence. */
  public A387579() {
    super(1, n -> n == 1 ? Z.ZERO : Z.valueOf(Jaguar.factor(new PrimeIndexPartition(Z.valueOf(n)).gcd(0)).bigOmega()));
  }
}
