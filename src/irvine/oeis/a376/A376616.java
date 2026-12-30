package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a049.A049445;

/**
 * A376616 Binary Niven numbers (A049445) k such that k/wt(k) is also a binary Niven number, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A376616 extends FilterSequence {

  /** Construct the sequence. */
  public A376616() {
    super(1, new A049445(), k -> {
      final Z m = k.divide(k.bitCount());
      return m.mod(m.bitCount()) == 0;
    });
  }
}
