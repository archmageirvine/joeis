package irvine.oeis.a295;

import irvine.oeis.FilterSequence;
import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a000.A000027;

/**
 * A295307 Numbers k such that k &gt; phi(sigma(k)), where phi = A000010 and sigma = A000203.
 * @author Gregory Morse
 */
public class A295307 extends FilterSequence {

  /** Construct the sequence. */
  public A295307() {
    super(1, new A000027(), n -> PhiSigmaFunctions.phiSigma(n).compareTo(n) < 0);
  }
}
