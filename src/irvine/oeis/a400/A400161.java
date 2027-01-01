package irvine.oeis.a400;

import irvine.oeis.FilterPositionSequence;

/**
 * A400161 Nonsquarefree numbers k such that their smallest non-unitary prime factor is larger than the smallest prime q for which valuation(A380459(k),q) &gt;= q.
 * @author Gregory Morse
 */
public class A400161 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A400161() {
    super(1, 1, new A400159(), n -> n.signum() > 0);
  }
}
