package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001222;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193510 Number of even divisors of Omega(n).
 * @author Gregory Morse
 */
public class A193510 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A193510() {
    super(1, new A001222(), n -> {
      if (n.isZero()) {
        return Z.ZERO;
      }
      final Z odd = Functions.SIGMA0.z(n.shiftRight(n.getLowestSetBit()));
      return Functions.SIGMA0.z(n).subtract(odd);
    });
  }
}
