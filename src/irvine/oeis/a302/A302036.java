package irvine.oeis.a302;

import irvine.oeis.FilterSequence;
import irvine.oeis.LudicSieve;
import irvine.oeis.a000.A000027;

/**
 * A302036 Ludic powers: numbers k such that A302031(k) &lt; 2; numbers k such that A260739(k) is a power of 2.
 * @author Gregory Morse
 */
public class A302036 extends FilterSequence {

  /** Construct the sequence. */
  public A302036() {
    this(new LudicSieve());
  }

  private A302036(final LudicSieve sieve) {
    super(1, new A000027(), n -> sieve.position(n)[1].bitCount() == 1);
  }
}
