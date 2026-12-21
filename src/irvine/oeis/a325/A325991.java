package irvine.oeis.a325;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.BiFunction;

import irvine.oeis.HeinzPartitionSequence;

/**
 * A325991 Heinz numbers of integer partitions such that not every orderless pair of distinct parts has a different sum.
 * @author Gregory Morse
 */
public class A325991 extends HeinzPartitionSequence {

  static boolean repeated(final int[] p, final BiFunction<Integer, Integer, ?> op) {
    final Set<Object> seen = new HashSet<>();
    final int[] parts = Arrays.stream(p).distinct().toArray();
    for (int k = 1; k < parts.length; ++k) {
      for (int j = 0; j < k; ++j) {
        if (!seen.add(op.apply(parts[j], parts[k]))) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A325991() {
    super(false, p -> repeated(p, (a, b) -> (long) a + b));
  }
}
