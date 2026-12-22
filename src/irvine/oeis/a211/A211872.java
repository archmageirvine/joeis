package irvine.oeis.a211;

import irvine.math.function.Functions;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A211872 For each triprime (A014612) less than or equal to n, sum the positive integers less than or equal to the number of divisors of the triprime.
 * @author Gregory Morse
 */
public class A211872 extends LambdaSequence {

  /** Construct the sequence. */
  public A211872() {
    super(1, n ->
      Integers.SINGLETON.sum(1, n,
        i -> (Functions.BIG_OMEGA.z(Z.valueOf(i)).equals(Z.THREE) ? Z.ONE : Z.ZERO)
        .multiply(Integers.SINGLETON.sum(1, Functions.SIGMA.z(0, Z.valueOf(i)).longValueExact(),
        j -> Z.valueOf(j)))));
  }
}
