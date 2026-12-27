package irvine.oeis.a133;

import irvine.oeis.a000.A000396;
import irvine.oeis.triangle.DivisorRows;

/**
 * A133031 Triangle read by rows: row n lists divisors of n-th perfect number A000396(n).
 * @author Gregory Morse
 */
public class A133031 extends DivisorRows {

  /** Construct the sequence. */
  public A133031() {
    super(1, new A000396(), DivisorRows::divisors);
  }
}
