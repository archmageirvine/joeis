package irvine.oeis.a320;

import irvine.oeis.a000.A000027;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A320261 Write n in binary, then modify each run of 0's and each run of 1's by prepending a 1. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A320261 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A320261() {
    super(1, new A000027(), 2, (d, k) -> "1" + String.valueOf(d).repeat(k));
  }
}
