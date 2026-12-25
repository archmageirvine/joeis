package irvine.oeis.a111;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A111984 Expansion of g.f.: A(x) = ( Sum_{n&gt;=0} (2*n+1)*8^n*x^(n*(n+1)/2) )^(1/3).
 * @author Gregory Morse
 */
public class A111984 extends RootSequence {

  /** Construct the sequence. */
  public A111984() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, 8, false)), 1, 3);
  }
}
