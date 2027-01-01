package irvine.oeis.a261;

import irvine.math.z.Z;

/**
 * A261073 Semiprimes whose prime factors are of equal binary length and which differ from each other in one bit position only.
 * @author Gregory Morse
 */
public class A261073 extends A261077 {

  @Override
  protected boolean accept(final Z p, final Z q) {
    return p.bitLength() == q.bitLength() && super.accept(p, q);
  }
}
