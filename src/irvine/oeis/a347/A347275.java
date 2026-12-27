package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347275 a(n) is the number of nonnegative ordered pairs (a,b) satisfying (a+b &lt;= n) and (a*b &lt;= n).
 * @author Gregory Morse
 */
public class A347275 extends LambdaSequence {

  /** Construct the sequence. */
  public A347275() {
    super(0, n ->
      (Z.valueOf(n).compareTo(Z.ONE) <= 0) ? Z.TWO.multiply(n).add(1) : Integers.SINGLETON.sum(1,
        Functions.SQRT.z(n).longValueExact(), i -> new Q(n, i).floor()).add(n).multiply(2)
        .subtract(Functions.SQRT.z(n).square()).subtract(1));
  }
}
