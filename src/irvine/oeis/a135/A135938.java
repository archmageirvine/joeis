package irvine.oeis.a135;

import irvine.oeis.triangle.DivisorRows;

/**
 * A135938 Irregular array where row n contains the positive divisors of A135937(n).
 * @author Gregory Morse
 */
public class A135938 extends DivisorRows {

  /** Construct the sequence. */
  public A135938() {
    super(1, new A135937(), DivisorRows::divisors);
  }
}
