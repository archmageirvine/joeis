package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A246444 Nonnegative integers k satisfying sin(k) &gt; sec(k).
 * @author Gregory Morse
 */
public class A246444 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A246444() {
    super(1, 0, k -> CR.valueOf(k).cos().compareTo(CR.ZERO) < 0);
  }
}
