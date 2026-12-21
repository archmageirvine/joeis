package irvine.oeis.a328;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A328608 Numbers whose binary indices have no part circularly followed by a divisor or a multiple.
 * @author Gregory Morse
 */
public class A328608 extends FilterSequence {

  /** Construct the sequence. */
  public A328608() {
    super(1, new A000027(), n -> {
      final int[] p = BinaryIndexRows.indices(n);
      for (int j = 1; j < p.length; ++j) {
        if (p[j] % p[j - 1] == 0) {
          return false;
        }
      }
      return p[p.length - 1] % p[0] != 0;
    });
  }
}
