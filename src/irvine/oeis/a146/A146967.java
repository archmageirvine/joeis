package irvine.oeis.a146;

import irvine.math.z.Z;

/**
 * A146967 Triangle read by rows: row n is the expansion of p(x,n)=If[n == 0, 1, (x + 1)^n + 2^(n - 3)*Sum[(2^(m - 1) +n*m - n + 1)*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}].
 * @author Gregory Morse
 */
public class A146967 extends A146765 {

  /** Construct the sequence. */
  public A146967() {
    super(n -> n - 3, (n, k) -> Z.ONE.shiftLeft(k - 1).add((long) n * (k - 1) + 1));
  }
}
