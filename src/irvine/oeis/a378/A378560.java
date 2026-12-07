package irvine.oeis.a378;

import irvine.oeis.a366.A366207;

/**
 * A378560 Numbers with the median of the digits equal to one of the digits.
 * @author Gregory Morse
 */
public class A378560 extends A366207 {

  /** Construct the sequence. */
  public A378560() {
    super((n, m) -> (m & 1) == 0 && n.toString().indexOf('0' + m / 2) >= 0);
  }
}
