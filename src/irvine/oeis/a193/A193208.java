package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193208 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n / Product_{k=1..n} (1 - k*x), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193208 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193208() {
    super((k, j) -> Functions.STIRLING2.z(k + j, k));
  }
}
