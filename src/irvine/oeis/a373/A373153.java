package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A373153 a(n) is -1, 0, or 1 such that a(n) == A276085(n) (mod 3), where A276085 is the primorial base log-function.
 * @author Gregory Morse
 */
public class A373153 extends LambdaSequence {

  /** Construct the sequence. */
  public A373153() {
    super(1, n -> {
      final Z u = Functions.VALUATION.z(Z.valueOf(n), Z.TWO).subtract(Functions.VALUATION.z(Z.valueOf(n), Z.THREE)).mod(Z.THREE);
      return Z.TWO.equals(u) ? Z.valueOf(-1) : u;
    });
  }
}
