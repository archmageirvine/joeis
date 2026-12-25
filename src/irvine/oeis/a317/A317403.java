package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A317403 a(n)=(-1)^((n-2)*(n-1)/2)*2^(n-1)*n^(n-3).
 * @author Gregory Morse
 */
public class A317403 extends LambdaSequence {

  /** Construct the sequence. */
  public A317403() {
    super(1, A317403::term);
  }

  private static Z term(final long n) {
    if (n < 3) {
      return Z.ONE;
    }
    final Z magnitude = Z.valueOf(n).pow(n - 3).shiftLeft(n - 1);
    final long r = n & 3;
    return r == 0 || r == 3 ? magnitude.negate() : magnitude;
  }
}
