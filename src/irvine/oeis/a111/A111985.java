package irvine.oeis.a111;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A111985 Expansion of g.f.: A(x) = (Sum_{n&gt;=0} (2*n+1)*8^n*x^(n*(n+1)/2))^(1/12).
 * @author Gregory Morse
 */
public class A111985 extends RootSequence {

  /** Construct the sequence. */
  public A111985() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, 8, false)), 1, 12);
  }
}
