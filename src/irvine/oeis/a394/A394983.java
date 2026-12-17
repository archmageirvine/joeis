package irvine.oeis.a394;

import irvine.math.z.Z;
import irvine.oeis.gf.ImplicitLogarithm;

/**
 * A394983 G.f. A(x) satisfies [x^n] exp( n*x*(1+n^2*x+(n^2*x)^2) - n*A(x) ) = 0 for n &gt;= 1.
 * @author Gregory Morse
 */
public class A394983 extends ImplicitLogarithm {

  /** Construct the sequence. */
  public A394983() {
    super(n -> n, (n, k) -> k > 3 ? Z.ZERO : n.pow(2 * k - 1).multiply(k));
  }
}
