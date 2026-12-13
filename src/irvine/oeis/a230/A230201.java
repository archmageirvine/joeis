package irvine.oeis.a230;

import irvine.oeis.FilterSequence;
import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a000.A000027;

/**
 * A230201 Numbers k such that sigma(phi(k)) &lt; k.
 * @author Gregory Morse
 */
public class A230201 extends FilterSequence {

  /** Construct the sequence. */
  public A230201() {
    super(1, new A000027(), n -> PhiSigmaFunctions.sigmaPhi(n).compareTo(n) < 0);
  }
}
