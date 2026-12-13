package irvine.oeis.a320;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A320263
 * @author Gregory Morse
 */
public class A320263 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A320263() {
    super(1, new A000027(), 2, (d, k) -> "0" + String.valueOf(d).repeat(k));
  }
}
