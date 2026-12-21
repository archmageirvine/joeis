package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A375863 a(1) = 0 and a(n) = A050603(n-1)^2 for n &gt; 0. Lexicographically earliest nonnegative sequence of integers such that the Gilbreath transform of a(1..n) gives floor(log_2(n)).
 * @author Gregory Morse
 */
public class A375863 extends LambdaSequence {

  /** Construct the sequence. */
  public A375863() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ZERO : Functions.VALUATION.z(Z.valueOf(n).subtract(Z.valueOf(n)
        .subtract(2).mod(Z.TWO)), Z.TWO).pow(2));
  }
}
