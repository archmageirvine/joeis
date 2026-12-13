package irvine.oeis.a353;

import irvine.oeis.FilterSequence;
import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a000.A000027;

/**
 * A353685 Numbers k for which phi(sigma(k)) &lt;= phi(k).
 * @author Gregory Morse
 */
public class A353685 extends FilterSequence {

  /** Construct the sequence. */
  public A353685() {
    super(1, new A000027(), n -> PhiSigmaFunctions.compareTotients(n) <= 0);
  }
}
