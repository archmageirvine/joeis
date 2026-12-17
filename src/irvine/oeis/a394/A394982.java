package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A394982 G.f. A(x) satisfies [x^n] exp( n*x*(1+n*x+(n*x)^2) - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A394982 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A394982() {
    super(n -> n, (n, k) -> k > 3 ? Z.ZERO : n.pow(k).multiply(k));
  }
}
