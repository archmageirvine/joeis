package irvine.oeis.a237;

import java.util.Arrays;
import java.util.function.IntPredicate;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A237685 Number of partitions of n having depth 1; see Comments.
 * @author Gregory Morse
 */
public class A237685 extends Sequence1 {

  private final IntPredicate mAccept;
  private int mN = 0;

  /**
   * Construct the sequence for a condition on the depth.
   * @param accept depth predicate
   */
  protected A237685(final IntPredicate accept) {
    mAccept = accept;
  }

  /** Construct the sequence. */
  public A237685() {
    this(d -> d == 1);
  }

  private static int depth(final int[] parts) {
    int length = parts.length;
    int depth = 0;
    while (true) {
      // Replace each run of equal parts by its sum, in place.
      int size = 0;
      for (int i = 0; i < length; ) {
        final int start = i;
        final int part = parts[i++];
        while (i < length && parts[i] == part) {
          ++i;
        }
        parts[size++] = (i - start) * part;
      }
      if (size == length) {
        return depth;
      }
      ++depth;
      length = size;
      Arrays.sort(parts, 0, length);
    }
  }

  @Override
  public Z next() {
    return IntegerPartition.count(++mN, p -> mAccept.test(depth(p)));
  }
}
