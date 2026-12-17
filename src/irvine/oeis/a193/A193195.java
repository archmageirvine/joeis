package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193195 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n / (1-x)^(n*(n+1)/2), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193195 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193195() {
    super((k, j) -> Binomial.binomial((long) k * (k + 1) / 2 + j - 1, j));
  }
}
