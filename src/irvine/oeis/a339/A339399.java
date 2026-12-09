package irvine.oeis.a339;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A339399 Pairwise listing of the partitions of k into two parts (s,t), with 0 &lt; s &lt;= t ordered by increasing values of s and where k = 2,3,... .
 * values of s and where k = 2,3,... .
 * @author Gregory Morse
 */
public class A339399 extends LambdaSequence {

  /** Construct the sequence. */
  public A339399() {
    this(false);
  }

  /**
   * Select the order of the two parts within each pair.
   * @param largerFirst put the larger part first
   */
  protected A339399(final boolean largerFirst) {
    super(1, n -> {
      final long index = (n - 1) / 2;
      final long sum = Functions.SQRT.z(Z.valueOf(index).shiftLeft(2).add(3)).longValueExact() + 1;
      final long small = index - (sum - 1) / 2 * (sum / 2) + 1;
      return Z.valueOf(((n & 1) != 0) == !largerFirst ? small : sum - small);
    });
  }
}
