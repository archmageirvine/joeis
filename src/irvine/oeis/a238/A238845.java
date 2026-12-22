package irvine.oeis.a238;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A238845 Prefix overlap between binary expansions of n and n+1.
 * @author Gregory Morse
 */
public class A238845 extends LambdaSequence {

  /** Construct the sequence. */
  public A238845() {
    super(0, n ->
      Z.valueOf(Functions.DIGIT_LENGTH.i(2, Z.valueOf(n).add(1)) - 1)
        .subtract(Functions.VALUATION.z(Z.valueOf(n).add(1), Z.TWO)).add(new Q(Z.valueOf(n)
        .add(1)).equals(new Q(Z.TWO).pow(Functions.VALUATION.z(Z.valueOf(n).add(1),
        Z.TWO).longValueExact())) ? Z.ONE : Z.ZERO)
        .subtract(Z.valueOf(n).equals(Z.ZERO) ? Z.ONE : Z.ZERO));
  }
}
