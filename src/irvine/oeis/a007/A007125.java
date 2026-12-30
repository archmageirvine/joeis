package irvine.oeis.a007;

import irvine.oeis.a002.A002854;
import irvine.oeis.gf.SeriesQuotientSequence;

/**
 * A007125 Number of connected strength-1 Eulerian graphs with n nodes, 2 of odd degree.
 * @author Gregory Morse
 */
public class A007125 extends SeriesQuotientSequence {

  /** Construct the sequence. */
  public A007125() {
    super(1, new A007124(), new A002854().prepend(1));
  }
}
