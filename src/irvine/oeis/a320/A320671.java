package irvine.oeis.a320;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A320671 G.f.: 1 / [ Sum_{n&gt;=0} (-1)^n * (2*n+1)*(9*n+1) * x^(n*(n+1)/2) ]^(1/3).
 * @author Gregory Morse
 */
public class A320671 extends RootSequence {

  /** Construct the sequence. */
  public A320671() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, -1, false).multiply(9L * k + 1)), -1, 3);
  }
}
