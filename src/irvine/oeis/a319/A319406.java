package irvine.oeis.a319;

import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A319406
 * @author Gregory Morse
 */
public class A319406 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A319406() {
    super(1, new A000040(), 2, (d, k) -> String.valueOf(d).repeat(k + 1));
  }
}
