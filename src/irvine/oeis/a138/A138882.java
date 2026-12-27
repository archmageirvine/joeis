package irvine.oeis.a138;

import irvine.oeis.a061.A061652;
import irvine.oeis.triangle.DivisorRows;

/**
 * A138882 Triangle read by rows: row n lists divisors of n-th even superperfect number A061652(n).
 * @author Gregory Morse
 */
public class A138882 extends DivisorRows {

  /** Construct the sequence. */
  public A138882() {
    super(1, new A061652(), DivisorRows::divisors);
  }
}
