package irvine.oeis.a146;

import irvine.math.z.Z;

/**
 * A146956 A functionally symmetric Polynomial as a triangle of coefficients: p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n - 2)*Sum[(2^(m-1) + 2*m-2 )*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146956 extends A146765 {

  /** Construct the sequence. */
  public A146956() {
    super(n -> n - 2, (n, k) -> Z.ONE.shiftLeft(k - 1).add(2L * k - 2));
  }
}
