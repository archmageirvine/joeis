package irvine.oeis.a114;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A114987 Numbers with a 3-almost prime number of prime divisors (counted with multiplicity).
 * @author Gregory Morse
 */
public class A114987 extends FilterSequence {

  /** Construct the sequence. */
  public A114987() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.BIG_OMEGA.z(Functions.BIG_OMEGA.z(n)).equals(Z.valueOf(3)));
  }
}
