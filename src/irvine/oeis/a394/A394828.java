package irvine.oeis.a394;

import irvine.math.z.Integers;
import irvine.oeis.a008.A008284;
import irvine.oeis.triangle.LambdaTable;

/**
 * A394828 Triangle T(n,k), n &gt;= 1, 1 &lt;= k &lt;= n, read by rows, where T(n,k) is the number of 1's in the partitions of n into exactly k parts.
 * @author Gregory Morse
 */
public class A394828 extends LambdaTable {

  /** Construct the sequence. */
  public A394828() {
    this(new A008284());
  }

  private A394828(final A008284 partitions) {
    super(1, 1, n -> new Integer[] {1, n}, (n, k) -> Integers.SINGLETON.sum(1, k - 1, i -> partitions.a(n - i, k - i)).add(n.equals(k) ? 1 : 0));
  }
}
