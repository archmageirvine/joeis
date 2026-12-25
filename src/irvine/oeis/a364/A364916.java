package irvine.oeis.a364;

import irvine.math.z.Z;
import irvine.oeis.partition.LinearCombinationCounts;
import irvine.oeis.partition.LinearCombinationCounts.Parts;
import irvine.oeis.triangle.LambdaArray;

/**
 * A364916 Array read by antidiagonals downwards where A(n,k) is the number of ways to write n as a nonnegative linear combination of the parts of a strict integer partition of k.
 * @author Gregory Morse
 */
public class A364916 extends LambdaArray {

  private final LinearCombinationCounts mCounts;
  private A364916(final LinearCombinationCounts counts) {
    super(0, (n, k) -> counts.get(k, n));
    mCounts = counts;
  }

  @Override
  public Z a(final long n, final long k) {
    return mCounts.get(k, n);
  }

  /** Construct the sequence. */
  public A364916() {
    this(new LinearCombinationCounts(Parts.DISTINCT));
  }
}
