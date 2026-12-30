package irvine.oeis.a117;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A117672 Numbers k such that |cos(k)*cos(k+2)| &lt; (cos(k+1))^2.
 * @author Gregory Morse
 */
public class A117672 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A117672() {
    super(1, 1, k -> CR.valueOf(k + 1).cos().square().multiply(2).compareTo(CR.ONE.sin().square()) > 0);
  }
}
