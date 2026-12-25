package irvine.oeis.a193;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A193236 Expansion of g.f.: ( Sum_{n&gt;=0} (-3)^n*(2*n+1)*x^(n*(n+1)/2) )^(-1/3).
 * @author Gregory Morse
 */
public class A193236 extends RootSequence {

  /** Construct the sequence. */
  public A193236() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, -3, false)), -1, 3);
  }
}
