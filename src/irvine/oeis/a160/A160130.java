package irvine.oeis.a160;

import irvine.math.z.Z;

/**
 * A160130 2 x 2 inner (dot) products taken on corresponding digits in Pi and e.
 * @author Gregory Morse
 */
public class A160130 extends A160036 {

  @Override
  protected Z combine(final Z p, final Z q, final Z r, final Z s) {
    return p.multiply(q).add(r.multiply(s));
  }
}
