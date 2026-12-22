package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A162318 A positive integer n is included if |d(n+1)-d(n)| = 2, where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A162318 extends FilterSequence {

  /** Construct the sequence. */
  public A162318() {
    super(1, new LambdaSequence(0, Z::valueOf), n ->
      Functions.SIGMA0.z(n.add(1)).subtract(Functions.SIGMA0.z(n)).abs().equals(Z.valueOf(2)));
  }
}
