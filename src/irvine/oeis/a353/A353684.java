package irvine.oeis.a353;

import irvine.oeis.FilterSequence;
import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a000.A000027;

/**
 * A353684
 * @author Gregory Morse
 */
public class A353684 extends FilterSequence {

  /** Construct the sequence. */
  public A353684() {
    super(1, new A000027(), n -> PhiSigmaFunctions.compareTotients(n) >= 0);
  }
}
