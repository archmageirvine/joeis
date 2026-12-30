package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a144.A144302;

/**
 * A376618 Odd binary Niven numbers (A144302) k such that k/wt(k) is also an odd binary Niven number, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A376618 extends FilterSequence {

  /** Construct the sequence. */
  public A376618() {
    super(1, new A144302(), k -> {
      final Z m = k.divide(k.bitCount());
      return m.isOdd() && m.mod(m.bitCount()) == 0;
    });
  }
}
