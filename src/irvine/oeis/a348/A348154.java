package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A348154 Number of inequivalent strip arrangements.
 * @author Gregory Morse
 */
public class A348154 extends LambdaSequence {

  /** Construct the sequence. */
  public A348154() {
    super(1, A348154::compute);
  }

  private static Z compute(final long n) {
    final long k = n / 2;
    final Z x = Z.valueOf(n);
    final Z y = x.subtract(1);
    return x.pow(n).subtract(y.pow(n)).add(x.pow(k)).add((n & 1) == 0 ? y.pow(k) : Z.ZERO).divide2();
  }
}
