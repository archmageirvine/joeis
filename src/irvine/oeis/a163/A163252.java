package irvine.oeis.a163;

import irvine.math.z.Z;
import irvine.oeis.recur.MexSequence;

/**
 * A163252 a(0) = 0, and a(n) is the least positive integer not occurring earlier in the sequence such that a(n-1) and a(n) differ in only one bit when written in binary.
 * @author Gregory Morse
 */
public class A163252 extends MexSequence {

  /** Construct the sequence. */
  public A163252() {
    super(0, (s, n) -> {
      final Z x = s.previous();
      for (int k = x.bitLength() - 1; k >= 0; --k) {
        if (x.testBit(k) && !s.contains(x.clearBit(k))) {
          return x.clearBit(k);
        }
      }
      int k = 0;
      while (x.testBit(k) || s.contains(x.setBit(k))) {
        ++k;
      }
      return x.setBit(k);
    }, "0");
  }
}
