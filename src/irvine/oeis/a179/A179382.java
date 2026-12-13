package irvine.oeis.a179;

import irvine.math.OddResidueOrbit;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A179382 a(n) is the smallest period of pseudo-arithmetic progression with initial term 1 and difference 2n-1.
 * @author Gregory Morse
 */
public class A179382 extends LambdaSequence {

  /** Construct the sequence. */
  public A179382() {
    super(1, n -> {
      final OddResidueOrbit orbit = new OddResidueOrbit(n - 1);
      Z result = Z.ZERO;
      do {
        orbit.advance();
        result = result.add(1);
      } while (orbit.value() != 1);
      return result;
    });
  }
}
