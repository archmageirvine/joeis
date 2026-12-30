package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;

/**
 * A376617 Binary Niven numbers (A049445) k such that m = k/wt(k) and m/wt(m) are also binary Niven numbers, where wt(k) = A000120(k) is the binary weight of k.
 * @author Gregory Morse
 */
public class A376617 extends FilterSequence {

  /** Construct the sequence. */
  public A376617() {
    super(1, new A376616(), k -> {
      final Z m = k.divide(k.bitCount());
      final Z q = m.divide(m.bitCount());
      return q.mod(q.bitCount()) == 0;
    });
  }
}
