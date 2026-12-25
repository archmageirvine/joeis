package irvine.oeis.a265;

import java.util.NavigableSet;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A265236 Number of solutions to the equation A x B = C, where A, B and C are nonnegative numbers appearing as (contiguous) substrings of the binary representation of n.
 * @author Gregory Morse
 */
public class A265236 extends LambdaSequence {

  /** Construct the sequence. */
  public A265236() {
    super(0, A265236::compute);
  }

  private static Z compute(final long n) {
    final NavigableSet<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    long count = 0;
    for (final Z x : values) {
      for (final Z y : values) {
        if (values.contains(x.multiply(y))) {
          ++count;
        }
      }
    }
    return Z.valueOf(count);
  }
}
