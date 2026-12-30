package irvine.oeis.a224;

import irvine.math.function.Functions;
import irvine.oeis.a134.A134204;

/**
 * A224229 a(0)=2; for n&gt;0, a(n) = smallest prime not occurring earlier in the sequence such that a(n-1)+a(n) is a multiple of floor(sqrt(n)). If no such prime exists, the sequence terminates.
 * @author Gregory Morse
 */
public class A224229 extends A134204 {

  @Override
  protected long modulus(final long n) {
    return Functions.SQRT.l(n);
  }
}
