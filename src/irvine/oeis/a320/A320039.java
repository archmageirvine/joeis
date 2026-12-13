package irvine.oeis.a320;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A320039
 * @author Gregory Morse
 */
public class A320039 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A320039() {
    super(1, new A000027(), 2, (d, k) -> String.valueOf(d).repeat(k) + "1");
  }
}
