package irvine.oeis.a108;

import irvine.math.z.Z;

/**
 * A108620 2*a(n) = A108618(n) + 3*A108619(n).
 * @author Gregory Morse
 */
public class A108620 extends A108618 {

  @Override
  protected Z select(final Z a, final Z b) {
    return a.add(b.multiply(3)).divide2();
  }
}
