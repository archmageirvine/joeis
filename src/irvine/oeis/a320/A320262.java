package irvine.oeis.a320;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A320262
 * @author Gregory Morse
 */
public class A320262 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A320262() {
    super(1, new A000027(), 2, (d, k) -> String.valueOf(d).repeat(k) + "0");
  }
}
