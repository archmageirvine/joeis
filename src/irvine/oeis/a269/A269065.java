package irvine.oeis.a269;

import irvine.oeis.a002.A002808;
import irvine.oeis.triangle.DivisorRows;

/**
 * A269065 Irregular triangle read by rows: row n lists divisors of n-th composite number.
 * @author Gregory Morse
 */
public class A269065 extends DivisorRows {

  /** Construct the sequence. */
  public A269065() {
    super(1, new A002808(), DivisorRows::divisors);
  }
}
