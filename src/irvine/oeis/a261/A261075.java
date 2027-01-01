package irvine.oeis.a261;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a001.A001358;

/**
 * A261075 Semiprimes whose prime factors are of equal binary length and which differ from each other in exactly three bit positions.
 * @author Gregory Morse
 */
public class A261075 extends A001358 {

  @Override
  protected boolean accept(final long x, final long y, final Z n, final Z prev) {
    final Z p = Functions.PRIME.z(x);
    final Z q = Functions.PRIME.z(y);
    return p.bitLength() == q.bitLength() && p.xor(q).bitCount() == 3;
  }
}
