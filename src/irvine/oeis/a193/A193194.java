package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193194 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n * (1+x)^(n*(n+1)/2), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193194 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193194() {
    super((k, j) -> Binomial.binomial((long) k * (k + 1) / 2, j));
  }
}
