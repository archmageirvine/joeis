package irvine.oeis.a230;

import irvine.oeis.FilterSequence;
import irvine.oeis.PhiSigmaFunctions;
import irvine.oeis.a000.A000027;

/**
 * A230203 Numbers k such that sigma(phi(k)) &gt; k.
 * @author Gregory Morse
 */
public class A230203 extends FilterSequence {

  /** Construct the sequence. */
  public A230203() {
    super(1, new A000027(), n -> PhiSigmaFunctions.sigmaPhi(n).compareTo(n) > 0);
  }
}
