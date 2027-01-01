package irvine.oeis.a392;

import java.util.BitSet;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A392701 Number of reversed integer partitions of n with all distinct 0-based partial alternating sums.
 * @author Gregory Morse
 */
public class A392701 extends PartitionPredicateSequence {

  protected A392701(final boolean trim) {
    super(0, true, p -> {
      final BitSet seen = new BitSet();
      seen.set(0, !trim);
      int sum = 0;
      for (int i = p.length - 1; i >= 0; --i) {
        sum = p[i] - sum;
        if (seen.get(sum)) {
          return false;
        }
        seen.set(sum);
      }
      return true;
    });
  }

  /** Construct the sequence. */
  public A392701() {
    this(false);
  }
}
