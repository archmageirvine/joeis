package irvine.oeis.a275;

import irvine.oeis.CatalanQPolynomials;
import irvine.oeis.triangle.FinitePolynomialRows;

/**
 * A275214 Triangle read by rows, a q-Narayana statistic on Catalan paths.
 * @author Gregory Morse
 */
public class A275214 extends FinitePolynomialRows {

  /** Construct the sequence. */
  public A275214() {
    super(0, 0, n -> n == 0 ? RING.one() : sum(0, n - 1, k -> CatalanQPolynomials.narayana(n, k)));
  }
}
