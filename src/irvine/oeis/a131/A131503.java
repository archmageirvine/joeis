package irvine.oeis.a131;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A131503 Nonnegative integers n for which cos(n) is positive.
 * @author Gregory Morse
 */
public class A131503 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A131503() {
    super(1, 0, k -> CR.valueOf(k).cos().compareTo(CR.ZERO) > 0);
  }
}
