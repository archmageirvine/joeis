package irvine.oeis.a354;

import java.util.Map;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A354614 Number of distinct substrings of length A342263(n) that appear at least twice in the binary expansion of n.
 * @author Gregory Morse
 */
public class A354614 extends LambdaSequence {

  /** Construct the sequence. */
  public A354614() {
    super(0, A354614::compute);
  }

  private static Z compute(final long n) {
    final Map<String, Integer> counts = BinarySubwords.occurrences(Long.toBinaryString(n));
    int max = 0;
    long count = 1;
    for (final Map.Entry<String, Integer> entry : counts.entrySet()) {
      final int length = entry.getKey().length();
      if (entry.getValue() > 1 && length >= max) {
        count = max == length ? count + 1 : 1;
        max = length;
      }
    }
    return Z.valueOf(count);
  }
}
