package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A370455 a(n) = greatest m such that 2^m divides prime(n+1)*prime(n+2) - prime(n)*prime(n+3).
 * @author Gregory Morse
 */
public class A370455 extends LambdaSequence {

  /** Construct the sequence. */
  public A370455() {
    super(1, n ->
      Functions.VALUATION.z(Functions.PRIME.z(Z.valueOf(n).add(1))
        .multiply(Functions.PRIME.z(Z.valueOf(n).add(2))).subtract(Functions.PRIME.z(n)
        .multiply(Functions.PRIME.z(Z.valueOf(n).add(3)))), Z.TWO));
  }
}
