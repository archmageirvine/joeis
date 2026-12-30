package irvine.oeis.a337;

import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A337976 Number of partitions of n into two distinct parts (s,t), such that s | t, (t-s) | n, and where n/(t-s) &lt;= s &lt; t.
 * @author Gregory Morse
 */
public class A337976 extends LambdaSequence {

  /** Construct the sequence. */
  public A337976() {
    super(1, n -> Integers.SINGLETON.sum(1, (n - 1) / 2, k -> n % (n - 2 * k) == 0 && n / (n - 2 * k) <= k && n % k == 0 ? Z.ONE : Z.ZERO));
  }
}
