package irvine.oeis.a212;

import irvine.math.graph.MatulaTreePolynomial;
import irvine.math.polynomial.Polynomial;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A212632 The domination number of the rooted tree with Matula-Goebel number n.
 * @author Gregory Morse
 */
public class A212632 extends LambdaSequence {

  /** Construct the sequence. */
  public A212632() {
    super(1, n -> {
      final Polynomial<Z> p = MatulaTreePolynomial.DOMINATING.polynomial(n);
      int k = 1;
      while (p.coeff(k).isZero()) {
        ++k;
      }
      return Z.valueOf(k);
    });
  }
}
