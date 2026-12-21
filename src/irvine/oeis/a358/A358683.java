package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A358683 a(n) is the sum of all divisors of all positive integers k where A182986(n) &lt; k &lt;= prime(n), n &gt;= 1.
 * @author Gregory Morse
 */
public class A358683 extends LambdaSequence {

  /** Construct the sequence. */
  public A358683() {
    super(1, n ->
      Integers.SINGLETON.sum((Z.ONE.equals(Z.valueOf(n)) ? Z.ONE : Functions.PRIME.z(Z.valueOf(n)
        .subtract(1)).add(1)).longValueExact(), Functions.PRIME.z(n).longValueExact(),
        k -> Functions.SIGMA1.z(Z.valueOf(k))));
  }
}
