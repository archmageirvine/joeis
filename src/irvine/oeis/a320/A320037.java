package irvine.oeis.a320;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A320037
 * @author Gregory Morse
 */
public class A320037 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A320037() {
    super(1, new A000027(), 2, (d, k) -> String.valueOf(d).repeat(k) + (1 - d));
  }
}
