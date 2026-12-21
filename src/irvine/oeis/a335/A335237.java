package irvine.oeis.a335;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.base.BinaryIndexRows;

/**
 * A335237 Numbers whose binary indices are not a singleton nor pairwise coprime.
 * @author Gregory Morse
 */
public class A335237 extends FilterSequence {

  /** Construct the sequence. */
  public A335237() {
    super(1, new A001477(), n -> {
      final int[] p = BinaryIndexRows.indices(n);
      for (int j = 1; j < p.length; ++j) {
        for (int i = 0; i < j; ++i) {
          if (Functions.GCD.i(p[i], p[j]) > 1) {
            return true;
          }
        }
      }
      return p.length == 0;
    });
  }
}
