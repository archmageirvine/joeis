package irvine.oeis.a175;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A175679 Numbers m such that arithmetic mean Ad(m) of divisors of m and arithmetic mean Ak(m) of numbers 1 &lt;= k &lt;= m are both integer.
 * @author Gregory Morse
 */
public class A175679 extends FilterSequence {

  /** Construct the sequence. */
  public A175679() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      n.isOdd() && Functions.SIGMA.z(1, n).mod(Functions.SIGMA.z(0, n)).equals(Z.valueOf(0)));
  }
}
