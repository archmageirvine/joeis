package irvine.oeis.a369;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A369273 Nonnegative numbers k satisfying sin(k) &lt; sin(k+1) &lt; sin(k+2).
 * @author Gregory Morse
 */
public class A369273 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A369273() {
    super(1, 0, k -> CR.valueOf(k).sin().compareTo(CR.valueOf(k + 1).sin()) < 0 && CR.valueOf(k + 1).sin().compareTo(CR.valueOf(k + 2).sin()) < 0);
  }
}
