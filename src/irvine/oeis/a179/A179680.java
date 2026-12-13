package irvine.oeis.a179;

import irvine.math.OddResidueOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A179680 The number of exponents &gt;1 in a recursive reduction of 2n-1 until reaching an odd part equal to 1.
 * @author Gregory Morse
 */
public class A179680 extends LambdaSequence {

  /** Construct the sequence. */
  public A179680() {
    super(1, n -> {
      final OddResidueOrbit orbit = new OddResidueOrbit(n - 1);
      Z result = Z.ZERO;
      do {
        final int exponent = orbit.advance();
        if (exponent > 1) {
          result = result.add(1);
        }
      } while (orbit.value() != 1);
      return result;
    });
  }
}
