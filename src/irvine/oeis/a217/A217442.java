package irvine.oeis.a217;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A217442 Numbers n such that d(prime(n) - 1) | n, where d(k) is the number of divisors of k.
 * @author Gregory Morse
 */
public class A217442 extends FilterSequence {

  /** Construct the sequence. */
  public A217442() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.mod(Functions.SIGMA.z(0, Functions.PRIME.z(n).subtract(1))).equals(Z.valueOf(0)));
  }
}
