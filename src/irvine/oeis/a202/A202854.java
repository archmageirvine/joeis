package irvine.oeis.a202;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A202854 The Matula-G\u00f6bel numbers of rooted trees T for which the sequence formed by the number of k-matchings of T (k=0,1,2,...) is palindromic.
 * @author Gregory Morse
 */
public class A202854 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A202854() {
    super(1, 1, n -> {
      final Polynomial<Z> p = MatulaTreePolynomial.MATCHING.polynomial(n);
      for (int k = 0; k < p.degree() - k; ++k) {
        if (!p.coeff(k).equals(p.coeff(p.degree() - k))) {
          return false;
        }
      }
      return true;
    });
  }
}
