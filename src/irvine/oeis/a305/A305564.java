package irvine.oeis.a305;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import java.util.Arrays;

/**
 * A305564 Number of finite sets of relatively prime positive integers with least common multiple n.
 * @author Gregory Morse
 */
public class A305564 extends LambdaSequence {

  /** Construct the sequence. */
  public A305564() {
    super(1, A305564::count);
  }

  static Z count(final long n) {
    final FactorSequence fs = Jaguar.factor(n);
    final int[] exponents = Arrays.stream(fs.toZArray()).mapToInt(fs::getExponent).toArray();
    return count(exponents, 0, 1);
  }

  private static Z count(final int[] e, final int k, final int size) {
    if (k == e.length) {
      return Z.ONE.shiftLeft(size).subtract(1);
    }
    // Include-exclude the absence of the two faces for the current exponent.
    final int r = e[k];
    return count(e, k + 1, Math.multiplyExact(size, r + 1))
      .subtract(count(e, k + 1, Math.multiplyExact(size, r)).multiply2())
      .add(count(e, k + 1, Math.multiplyExact(size, r - 1)));
  }
}
