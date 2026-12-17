package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.gf.WeightedSelfComposition;

/**
 * A193207 G.f. satisfies: A(A(x)) = Sum_{n&gt;=1} a(n)*x^n * Product_{k=1..n} (1 + k*x), where g.f. A(x) = Sum_{n&gt;=1} a(n)*x^n.
 * @author Gregory Morse
 */
public class A193207 extends WeightedSelfComposition {

  /** Construct the sequence. */
  public A193207() {
    super((k, j) -> j > k ? Z.ZERO : Functions.STIRLING1.z(k + 1, k + 1 - j).abs());
  }
}
