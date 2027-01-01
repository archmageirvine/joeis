package irvine.oeis.a261;

import irvine.math.z.Z;

/**
 * A261077 Semiprimes whose prime factors differ from each other in one bit position only.
 * @author Gregory Morse
 */
public class A261077 extends A261078 {

  @Override
  protected boolean accept(final Z p, final Z q) {
    return p.xor(q).bitCount() == 1;
  }
}
