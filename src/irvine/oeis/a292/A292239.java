package irvine.oeis.a292;

import irvine.math.OddResidueOrbit;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A292239 A multiplicative encoding for the exponents of 2 obtained when using Shevelev's algorithm for computing A002326.
 * @author Gregory Morse
 */
public class A292239 extends LambdaSequence {

  /** Construct the sequence. */
  public A292239() {
    super(0, n -> {
      final OddResidueOrbit orbit = new OddResidueOrbit(n);
      Z result = Z.ONE;
      do {
        final int exponent = orbit.advance();
        result = result.multiply(Functions.PRIME.z(exponent));
      } while (orbit.value() != 1);
      return result;
    });
  }
}
