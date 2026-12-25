package irvine.oeis.a265;

import java.util.NavigableSet;

import irvine.math.BinarySubwords;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A265008 Number of positive solutions to the equation A x B = C, where A, B and C are made from (contiguous) substrings of the binary representation of n.
 * @author Gregory Morse
 */
public class A265008 extends LambdaSequence {

  /** Construct the sequence. */
  public A265008() {
    super(1, A265008::compute);
  }

  private static Z compute(final long n) {
    final NavigableSet<Z> values = BinarySubwords.values(Long.toBinaryString(n));
    values.remove(Z.ZERO);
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
