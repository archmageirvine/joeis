package irvine.oeis.a327;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A327643 Number of refinement sequences n -&gt; ... -&gt; {1}^n, where in each step one part is replaced by a partition of itself into two smaller parts (in weakly decreasing order).
 * @author Gregory Morse
 */
public class A327643 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A327643() {
    super(1, new long[] {1}, (n, a) -> Integers.SINGLETON.sum(1, n / 2, k -> Binomial.binomial(n - 2,
            k - 1).multiply(a.apply(k)).multiply(a.apply(n - k))));
  }
}
