package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175786 Numbers n such that the number of prime divisors of n (counted with multiplicity) is not a divisor of phi(n).
 * @author Gregory Morse
 */
public class A175786 extends FilterSequence {

  /** Construct the sequence. */
  public A175786() {
    super(1, new LambdaSequence(2, Z::valueOf), n -> !Functions.PHI.z(n).mod(Functions.BIG_OMEGA.z(n)).equals(Z.valueOf(0)));
  }
}
