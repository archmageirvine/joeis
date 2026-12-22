package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A115379 Number of positive integers k &lt; n such that n XOR k &lt; n and gcd(n,k) is odd.
 * @author Gregory Morse
 */
public class A115379 extends LambdaSequence {

  /** Construct the sequence. */
  public A115379() {
    super(0, n ->
      Integers.SINGLETON.sum(0, n, k -> ((Z.valueOf(n).xor(Z.valueOf(k))
        .compareTo(Z.valueOf(n)) < 0) && Functions.GCD.z(Z.valueOf(n),
        Z.valueOf(k)).isOdd()) ? Z.ONE : Z.ZERO));
  }
}
