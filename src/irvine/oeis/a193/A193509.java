package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001222;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A193509 Number of odd divisors of Omega(n).
 * @author Gregory Morse
 */
public class A193509 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A193509() {
    super(1, new A001222(), n -> {
      if (n.isZero()) {
        return Z.ZERO;
      }
      final Z odd = Functions.SIGMA0.z(n.shiftRight(n.getLowestSetBit()));
      return odd;
    });
  }
}
