package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A307118 a(1) = 0; for n&gt;1, a(n) = dr(n-1) + dr(n) + dr(n+1), where dr(n) is the number of nontrivial divisors of n (A070824).
 * @author Gregory Morse
 */
public class A307118 extends LambdaSequence {

  /** Construct the sequence. */
  public A307118() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ZERO : ((Z.valueOf(n).subtract(1)
        .compareTo(Z.TWO) < 0) ? Z.ZERO : Functions.SIGMA0.z(Z.valueOf(n).subtract(1)).subtract(2))
        .add((Z.valueOf(n).compareTo(Z.TWO) < 0) ? Z.ZERO : Functions.SIGMA0.z(n).subtract(2))
        .add((Z.valueOf(n).add(1).compareTo(Z.TWO) < 0) ? Z.ZERO : Functions.SIGMA0.z(Z.valueOf(n)
        .add(1)).subtract(2)));
  }
}
