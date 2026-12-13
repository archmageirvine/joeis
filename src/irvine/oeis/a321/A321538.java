package irvine.oeis.a321;

import irvine.oeis.base.DigitRunEditSequence;

/**
 * A321538 a(n) = A321536(A321537(n)).
 * @author Gregory Morse
 */
public class A321538 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A321538() {
    super(0, new A321537(), 10, (d, k) -> String.valueOf(d).repeat(k + 1));
  }
}
