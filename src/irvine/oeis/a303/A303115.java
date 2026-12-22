package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A303115 Total area of the family of rectangles with side lengths p and q such that n = p + q, p &lt; q, and |q-p| is not semiprime.
 * @author Gregory Morse
 */
public class A303115 extends LambdaSequence {

  /** Construct the sequence. */
  public A303115() {
    super(1, n ->
      Integers.SINGLETON.sum(1, new Q(Z.valueOf(n).subtract(1), 2).floor().longValueExact(),
        i -> Z.valueOf(n).subtract(i).multiply(i).multiply(Z.ONE
        .subtract(Functions.BIG_OMEGA.z(Z.valueOf(n).subtract(Z.TWO
        .multiply(i))).equals(Z.TWO) ? Z.ONE : Z.ZERO))));
  }
}
