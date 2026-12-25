package irvine.oeis.a202;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A202438 G.f.: A(x) = ( Sum_{n&gt;=0} 9^n*(2*n+1) * (-x)^(n*(n+1)/2) )^(-1/3).
 * @author Gregory Morse
 */
public class A202438 extends RootSequence {

  /** Construct the sequence. */
  public A202438() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, 9, true)), -1, 3);
  }
}
