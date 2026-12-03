package irvine.oeis.a286;

import irvine.math.z.Binomial;
import irvine.math.z.Z;

/**
 * A286785 Triangle T(n,k) read by rows: coefficients of polynomials P_n(t) defined in Formula section.
 * @author Gregory Morse
 */
public class A286785 extends DiagramTriangle {

  /** Construct the sequence. */
  public A286785() {
    super(n -> Math.max(n, 1), (n, k) -> n == 0 ? Z.ONE
      : Binomial.binomial(n - 1L, k).multiply(Binomial.binomial(2L * n + 2, n - k)).divide(n + 1L));
  }
}
