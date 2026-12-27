package irvine.oeis.a273;

import irvine.oeis.a091.A091236;
import irvine.oeis.triangle.DivisorRows;

/**
 * A273164 Irregular array read by rows: T(n, k) giving in row n the divisors of nonprime numbers that are 3 (mod 4).
 * @author Gregory Morse
 */
public class A273164 extends DivisorRows {

  /** Construct the sequence. */
  public A273164() {
    super(1, new A091236(), DivisorRows::divisors);
  }
}
