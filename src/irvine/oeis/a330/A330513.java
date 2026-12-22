package irvine.oeis.a330;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A330513 a(n) = a(n-1) + a(floor(n/4)), a(1)=a(2)=a(3) = 1.
 * @author Gregory Morse
 */
public class A330513 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A330513() {
    super(1, new long[] {1, 1, 1}, (n, a) -> a.apply(n - 1).add(a.apply(n / 4)));
  }
}
