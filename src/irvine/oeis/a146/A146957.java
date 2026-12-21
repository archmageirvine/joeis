package irvine.oeis.a146;

import irvine.math.z.Z;

/**
 * A146957 A functionally symmetric Polynomial as a triangle of coefficients: p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n - 2)*Sum[(3^(m-1) + 2*m-1 )*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]].
 * @author Gregory Morse
 */
public class A146957 extends A146765 {

  /** Construct the sequence. */
  public A146957() {
    super(n -> n - 2, (n, k) -> Z.THREE.pow(k - 1).add(2L * k - 1));
  }
}
