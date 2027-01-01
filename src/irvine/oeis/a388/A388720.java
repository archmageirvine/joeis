package irvine.oeis.a388;

import irvine.oeis.PartitionPredicateSequence;

/**
 * A388720 Number of multisets summing to n (or reversed partitions of n) with superdiagonal run-lengths.
 * @author Gregory Morse
 */
public class A388720 extends PartitionPredicateSequence {

  protected A388720(final int shift) {
    super(0, true, p -> {
      int required = shift;
      for (int i = p.length; i > 0; ) {
        final int end = i--;
        while (i > 0 && p[i - 1] == p[i]) {
          --i;
        }
        if (end - i < ++required) {
          return false;
        }
      }
      return true;
    });
  }

  /** Construct the sequence. */
  public A388720() {
    this(0);
  }
}
