package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193209 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n * (1 + n*x)^n, where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193209 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193209() {
    super((k, j) -> Binomial.binomial(k, j).multiply(Z.valueOf(k).pow(j)));
  }
}
