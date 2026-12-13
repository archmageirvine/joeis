package irvine.oeis.a319;

import irvine.oeis.a000.A000040;
import irvine.oeis.base.DigitRunEditSequence;

/**
 * A319406 Write n-th prime in binary, then increase each run of 0's by one 0, and increase each run of 1's by one 1. a(n) is the decimal equivalent of the result.
 * @author Gregory Morse
 */
public class A319406 extends DigitRunEditSequence {

  /** Construct the sequence. */
  public A319406() {
    super(1, new A000040(), 2, (d, k) -> String.valueOf(d).repeat(k + 1));
  }
}
