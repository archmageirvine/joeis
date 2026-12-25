package irvine.oeis.a324;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimorialDigits;
import irvine.oeis.triangle.LambdaArray;

/**
 * A324351 Square array read by antidiagonals: A(x,y) is the result from writing x and y in primorial base (A049345) and starting from their least significant ends, always choosing a minimal digit from each digit position, and converting back to decimal.
 * @author Gregory Morse
 */
public class A324351 extends LambdaArray {

  /** Construct the sequence. */
  public A324351() {
    super(0, 0, 0, -1, (n, k) -> PrimorialDigits.combine(n, k, true));
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : PrimorialDigits.combine(n, k, true);
  }
}
