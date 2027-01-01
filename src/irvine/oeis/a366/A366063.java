package irvine.oeis.a366;

import java.util.Arrays;

import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A366063 Irregular triangle read by rows: T(n,k) is the number of partitions of n that have depth k.
 * @author Gregory Morse
 */
public class A366063 extends BaseTriangle {

  /** Construct the sequence. */
  public A366063() {
    super(1, 1, 0, r -> 32 - Integer.numberOfLeadingZeros(r + 1));
  }

  private int depth(final int[] p) {
    final int[] parts = p.clone();
    int len = parts.length;
    int depth = 0;
    while (true) {
      int size = 0;
      for (int i = 0; i < len; ) {
        final int start = i++;
        while (i < len && parts[i] == parts[start]) {
          ++i;
        }
        parts[size++] = (i - start) * parts[start];
      }
      if (size == len) {
        return depth;
      }
      ++depth;
      len = size;
      Arrays.sort(parts, 0, len);
    }
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return IntegerPartition.count(n, p -> depth(p) == k);
  }
}
