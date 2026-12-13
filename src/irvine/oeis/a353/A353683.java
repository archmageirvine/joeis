package irvine.oeis.a353;

import irvine.oeis.FilterSequence;
import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a000.A000027;

/**
 * A353683 Numbers k for which phi(sigma(k)) &gt; phi(k).
 * @author Gregory Morse
 */
public class A353683 extends FilterSequence {

  /** Construct the sequence. */
  public A353683() {
    super(1, new A000027(), n -> PhiSigmaFunctions.compareTotients(n) > 0);
  }
}
