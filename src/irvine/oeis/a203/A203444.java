package irvine.oeis.a203;

import irvine.factor.util.DedekindPsiPreimage;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A203444 Numbers in range of Dedekind Psi function: A001615.
 * @author Gregory Morse
 */
public class A203444 extends FilterSequence {

  /** Construct the sequence. */
  public A203444() {
    super(1, new A000027(), DedekindPsiPreimage::exists);
  }
}
