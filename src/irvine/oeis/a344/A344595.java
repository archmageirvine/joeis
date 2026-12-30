package irvine.oeis.a344;

import irvine.oeis.DirectSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a011.A011772;

/**
 * A344595 Numbers k such that A011772(k) &gt; A344878(k) and A011772(k) is a divisor of A344875(k).
 * @author Gregory Morse
 */
public class A344595 extends FilterSequence {

  private static final DirectSequence INDEX = new A011772();
  private static final DirectSequence LCM = new A344878();

  /** Construct the sequence. */
  public A344595() {
    super(1, new A344974(), k -> INDEX.a(k).compareTo(LCM.a(k)) > 0);
  }
}
