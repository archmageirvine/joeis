package irvine.oeis.a143;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A143091 a(n) = a(floor(2n/3)) + a(floor(n/3)) starting a(0)=a(1)=1.
 * @author Gregory Morse
 */
public class A143091 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A143091() {
    super(0, new long[] {1, 1}, (n, a) -> a.apply(2 * n / 3).add(a.apply(n / 3)));
  }
}
