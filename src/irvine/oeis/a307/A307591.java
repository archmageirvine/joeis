package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.oeis.a300.A300868;

/**
 * A307591 Lexicographically earliest sequence of distinct positive terms such that, for any n &gt; 0, A000196(2*a(n) + a(n+1)) is a Fibbinary number (A003714).
 * @author Gregory Morse
 */
public class A307591 extends A300868 {

  @Override
  protected long value(final long n, final long a, final long b, final long k) {
    return Functions.SQRT.l(2 * b + k);
  }
}
