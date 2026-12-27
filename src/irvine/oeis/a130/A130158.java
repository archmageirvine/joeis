package irvine.oeis.a130;

import irvine.oeis.triangle.DivisorRows;

/**
 * A130158 Table read by rows in which row n lists the positive divisors of A130157(n).
 * @author Gregory Morse
 */
public class A130158 extends DivisorRows {

  /** Construct the sequence. */
  public A130158() {
    super(1, new A130157(), DivisorRows::divisors);
  }
}
