package irvine.oeis.a400;

import irvine.oeis.FilterPositionSequence;

/**
 * A400160 Numbers k such that either the smallest prime q for which valuation(A380459(k),q) &gt;= q is their smallest nonunitary prime factor, or such prime q does not exist (in which case k is by necessity squarefree).
 * @author Gregory Morse
 */
public class A400160 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A400160() {
    super(1, 1, new A400159(), 0L);
  }
}
