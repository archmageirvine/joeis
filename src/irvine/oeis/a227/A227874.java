package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227874 Numbers n such that tau(n+1) - tau(n) = -2, where tau(n) = the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A227874 extends FilterSequence {

  /** Construct the sequence. */
  public A227874() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.SIGMA.z(0, n).subtract(2).equals(Functions.SIGMA.z(0, n.add(1))));
  }
}
