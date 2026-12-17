package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193206 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n * (Sum_{k&gt;=0} C(n+k-1,k)^2*x^k), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193206 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193206() {
    super((k, j) -> Binomial.binomial(k + j - 1, j).square());
  }
}
