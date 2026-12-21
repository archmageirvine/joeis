package irvine.oeis.a375;

import irvine.math.z.Z;

/**
 * A375452 Expansion of g.f. A(x) satisfying [x^n] x*A'(x) / (1 - n*A(x)) = n^n for n &gt;= 1.
 * @author Gregory Morse
 */
public class A375452 extends A375449 {

  @Override
  protected Z target(final int n) {
    return Z.valueOf(n).pow(n - 1);
  }
}
