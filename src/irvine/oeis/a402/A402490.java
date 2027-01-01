package irvine.oeis.a402;

import java.util.BitSet;

import irvine.oeis.ParallelPermutationSequence;

/**
 * A402490 allocated for Alp Albayrak.
 * @author Sean A. Irvine
 */
public class A402490 extends ParallelPermutationSequence {

  @Override
  protected long count(final int[] p) {
    final BitSet b = new BitSet();
    for (int k = 0; k < p.length; ++k) {
      int acc = 0;
      for (int j = k; j < p.length; ++j) {
        acc += p[j] + 1;
        b.set(acc);
      }
    }
    return b.cardinality();
  }
}
