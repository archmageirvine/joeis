package irvine.oeis.a373;

import irvine.math.z.Binomial;
import irvine.oeis.DirectSequence;
import irvine.oeis.a000.A000166;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A373418 Triangle read by rows: T(n,k) is the number of permutations in symmetric group S_n with (n-k) fixed points and an odd number of non-fixed point cycles. Equivalent to the number of cycles of n items with cycle type defined by non-unity partitions of k &lt;= n that contain an odd number of parts.
 * @author Gregory Morse
 */
public class A373418 extends LambdaTriangle {

  /** Construct the sequence. */
  public A373418() {
    this(DirectSequence.forceCreate(0, new A000166()));
  }

  private A373418(final DirectSequence derangements) {
    super(0, (n, k) -> Binomial.binomial(n, k).multiply(derangements.a(k).add(k - 1L).divide2()));
  }
}
