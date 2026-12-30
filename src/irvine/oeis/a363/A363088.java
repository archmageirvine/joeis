package irvine.oeis.a363;

import irvine.math.cr.CR;
import irvine.oeis.FilterNumberSequence;

/**
 * A363088 Positive numbers k for which sin(k) &gt;= cos(k).
 * @author Gregory Morse
 */
public class A363088 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A363088() {
    super(1, 1, k -> CR.valueOf(k).sin().compareTo(CR.valueOf(k).cos()) > 0);
  }
}
