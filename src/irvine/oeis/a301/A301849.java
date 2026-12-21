package irvine.oeis.a301;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301849 The Pagoda sequence: a sequence with isolated zeros in its number wall over finite fields.
 * @author Gregory Morse
 */
public class A301849 extends LambdaSequence {

  /** Construct the sequence. */
  public A301849() {
    super(0, n ->
      (Z.valueOf(n).add(1).equals(Z.ZERO) ? Z.ZERO : (Z.valueOf(n)
        .add(1).testBit(Math.toIntExact(Functions.VALUATION.z(Z.valueOf(n).add(1), Z.TWO)
        .add(1).longValueExact())) ? Z.ONE : Z.ZERO)).subtract(Z.valueOf(n)
        .subtract(1).equals(Z.ZERO) ? Z.ZERO : (Z.valueOf(n)
        .subtract(1).testBit(Math.toIntExact(Functions.VALUATION.z(Z.valueOf(n).subtract(1), Z.TWO)
        .add(1).longValueExact())) ? Z.ONE : Z.ZERO)));
  }
}
