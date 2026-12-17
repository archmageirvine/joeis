package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193192 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n * (1+x)^(n^2), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193192 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193192() {
    super((k, j) -> Binomial.binomial((long) k * k, j));
  }
}
