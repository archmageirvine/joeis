package irvine.oeis.a096;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A096490 Numbers k such that sigma_2(k) &gt;= (3/2) * k^2, where sigma_2(k) is the sum of the squares of the divisors of k.
 * @author Gregory Morse
 */
public class A096490 extends FilterSequence {

  /** Construct the sequence. */
  public A096490() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> new Q(Functions.SIGMA.z(2, n), n.square()).compareTo(new Q(3, 2)) >= 0);
  }
}
