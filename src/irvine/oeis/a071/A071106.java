package irvine.oeis.a071;

import irvine.math.z.Z;

/**
 * A071106 Number of perfect matchings in variant of right triangle graph with n edges where n runs through numbers congruent to 0 or 3 mod 4.
 * @author Gregory Morse
 */
public class A071106 extends A071105 {

  @Override
  public Z next() {
    Z t;
    do {
      t = super.next();
    } while (t.isZero());
    return t;
  }
}
