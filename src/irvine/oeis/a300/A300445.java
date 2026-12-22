package irvine.oeis.a300;

import irvine.math.z.Binomial;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A300445 a(n) is the maximum value of the quartet index of a bifurcating rooted tree with n leaves.
 * @author Gregory Morse
 */
public class A300445 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A300445() {
    super(1, new long[] {0, 0, 0}, (n, a) -> a.apply(n / 2).add(a.apply((n + 1) / 2))
            .add(Binomial.binomial(n / 2, 2).multiply(Binomial.binomial((n + 1) / 2, 2))));
  }
}
