package irvine.oeis.a330;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A330358 a(n) = n mod 5 + n mod 25 + ... + n mod 5^k, where 5^k &lt;= n &lt; 5^(k+1).
 * @author Gregory Morse
 */
public class A330358 extends LambdaSequence {

  /** Construct the sequence. */
  public A330358() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(5, Z.valueOf(n))))
        .subtract(1).longValueExact(), j -> Z.valueOf(n).mod(Z.FIVE.pow(j))));
  }
}
