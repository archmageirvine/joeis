package irvine.oeis.a385;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A385152 Pentagonal numbers that are one-fifth of another pentagonal number.
 * @author Gregory Morse
 */
public class A385152 extends Sequence1 {

  private int mIndex = -1;

  @Override
  public Z next() {
    if (mIndex == -1) {
      mIndex = 1;
      return Z.ZERO;
    }
    // 24P(k) + 1 = (6k - 1)^2. The positive solutions of x^2 - 5y^2 = -4
    // are (Lucas(j), Fibonacci(j)) for odd j; both roots must be 5 mod 6.
    while (true) {
      mIndex += 2;
      final Z y = Functions.FIBONACCI.z(mIndex);
      if (y.mod(6) == 5 && Functions.LUCAS.z(mIndex).mod(6) == 5) {
        return y.square().subtract(1).divide(24);
      }
    }
  }
}
