package irvine.oeis.a202;

import irvine.oeis.gf.TriangularSupportSequence;
import irvine.oeis.transform.RootSequence;

/**
 * A202143 G.f. 1/[Sum_{n&gt;=0} (2*n+1)*(-x)^(n*(n+1)/2)].
 * @author Gregory Morse
 */
public class A202143 extends RootSequence {

  /** Construct the sequence. */
  public A202143() {
    super(0, new TriangularSupportSequence(1, k -> TriangularSupportSequence.weighted(k, 1, true)), -1, 1);
  }
}
