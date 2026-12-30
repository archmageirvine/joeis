package irvine.oeis.a246;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A246389 Nonnegative integers k satisfying sin(k) &gt;= 0 and sin(k+1) &gt;= 0.
 * @author Gregory Morse
 */
public class A246389 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A246389() {
    super(0, 0, k -> k == 0 || (CR.valueOf(k).sin().compareTo(CR.ZERO) > 0 && CR.valueOf(k + 1).sin().compareTo(CR.ZERO) > 0));
  }
}
