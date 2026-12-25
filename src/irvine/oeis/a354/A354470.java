package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.transform.PrimorialDigits;
import irvine.oeis.triangle.LambdaArray;

/**
 * A354470 Square array A(n, k), n, k &gt;= 0, read by antidiagonals; the primorial base expansion of A(n, k) is obtained by adding componentwise and reducing modulo their radix the digits of the primorial base expansions of n and k.
 * @author Gregory Morse
 */
public class A354470 extends LambdaArray {

  /** Construct the sequence. */
  public A354470() {
    super(0, 0, 0, -1, (n, k) -> PrimorialDigits.combine(n, k, false));
  }

  @Override
  public Z a(final long n, final long k) {
    return n < 0 || k < 0 ? Z.ZERO : PrimorialDigits.combine(n, k, false);
  }
}
