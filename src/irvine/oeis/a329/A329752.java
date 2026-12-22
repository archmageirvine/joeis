package irvine.oeis.a329;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A329752 a(0) = 0, a(n) = a(floor(n/2)) + (n mod 2) * floor(log_2(2n))^2 for n &gt; 0.
 * @author Gregory Morse
 */
public class A329752 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A329752() {
    super(0, new long[] {0}, (n, a) -> a.apply(n / 2)
            .add((n & 1) * (Long.SIZE - Long.numberOfLeadingZeros(n)) * (Long.SIZE - Long.numberOfLeadingZeros(n))));
  }
}
