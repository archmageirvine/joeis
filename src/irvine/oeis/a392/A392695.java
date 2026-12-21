package irvine.oeis.a392;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A392695 Numbers whose prime indices are the 0-prepended first sums of some finite sequence of distinct positive integers.
 * @author Gregory Morse
 */
public class A392695 extends HeinzPartitionSequence {

  protected A392695(final boolean reverse, final boolean includeZero) {
    super(true, p -> {
      final Set<Integer> seen = new HashSet<>();
      if (includeZero) {
        seen.add(0);
      }
      int sum = 0;
      for (int k = 0; k < p.length; ++k) {
        sum = p[reverse ? k : p.length - 1 - k] - sum;
        if (!seen.add(sum)) {
          return false;
        }
      }
      return true;
    });
  }

  /** Construct the sequence. */
  public A392695() {
    this(false, true);
  }
}
