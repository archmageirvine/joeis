package irvine.oeis.a193;

import irvine.math.z.Binomial;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193204 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n / (1-2^n*x)^n, where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193204 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193204() {
    super((k, j) -> Binomial.binomial(k + j - 1, j).shiftLeft(Math.multiplyExact(k, j)));
  }
}
