package irvine.oeis.a146;

import irvine.math.z.Z;

/**
 * A146954 A functionally symmetric Polynomial as a triangle of coefficients: p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n - 4)*Sum[(2^m + 2*m + 2)*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146954 extends A146765 {

  /** Construct the sequence. */
  public A146954() {
    super(n -> n - 4, (n, k) -> Z.ONE.shiftLeft(k).add(2L * k + 2));
  }
}
