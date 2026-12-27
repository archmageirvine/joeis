package irvine.oeis.a377;

import irvine.oeis.a000.A000110;
import irvine.oeis.triangle.DivisorRows;

/**
 * A377801 Irregular triangle read by rows: row n lists divisors of n-th Bell number.
 * @author Gregory Morse
 */
public class A377801 extends DivisorRows {

  /** Construct the sequence. */
  public A377801() {
    super(0, new A000110(), DivisorRows::divisors);
  }
}
