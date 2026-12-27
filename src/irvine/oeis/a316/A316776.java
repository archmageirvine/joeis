package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316776 a(n) is the number of integers 0 &lt; k &lt; n such that n^2 - k^2 is a semiprime.
 * @author Gregory Morse
 */
public class A316776 extends LambdaSequence {

  /** Construct the sequence. */
  public A316776() {
    super(1, n ->
      Integers.SINGLETON.sum(1, Z.valueOf(n).subtract(1).longValueExact(),
        k -> Functions.BIG_OMEGA.z(Z.valueOf(n).square().subtract(Z.valueOf(k)
        .square())).equals(Z.TWO) ? Z.ONE : Z.ZERO));
  }
}
