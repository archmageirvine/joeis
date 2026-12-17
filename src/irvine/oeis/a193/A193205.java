package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193205 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n * (Sum_{k=0..n} C(n,k)^2*x^k), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193205 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193205() {
    super((k, j) -> Binomial.binomial(k, j).square());
  }
}
