package irvine.oeis.a328;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A328593 Numbers whose binary indices have no consecutive divisible parts.
 * @author Gregory Morse
 */
public class A328593 extends FilterSequence {

  /** Construct the sequence. */
  public A328593() {
    super(1, new A001477(), n -> {
      final int[] p = BinaryIndexRows.indices(n);
      for (int j = 1; j < p.length; ++j) {
        if (p[j] % p[j - 1] == 0) {
          return false;
        }
      }
      return true;
    });
  }
}
