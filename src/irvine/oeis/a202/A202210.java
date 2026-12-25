package irvine.oeis.a202;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A202210 G.f.: A(x) = ( Sum_{n&gt;=0} 3^n*(2*n+1) * x^(n*(n+1)/2) )^(1/3).
 * @author Gregory Morse
 */
public class A202210 extends RootSequence {

  /** Construct the sequence. */
  public A202210() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, 3, false)), 1, 3);
  }
}
