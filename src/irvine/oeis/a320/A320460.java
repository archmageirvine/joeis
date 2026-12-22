package irvine.oeis.a320;

import irvine.math.z.Binomial;
import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A320460 Alphabetic length of a divide-and-conquer approach to the regular expression for permutations of n symbols.
 * @author Gregory Morse
 */
public class A320460 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A320460() {
    super(1, new long[] {1}, (n, a) -> a.apply(n / 2).add(a.apply((n + 1) / 2))
            .multiply(Binomial.binomial(n, n / 2)));
  }
}
