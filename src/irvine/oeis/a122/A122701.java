package irvine.oeis.a122;

import irvine.oeis.recur.EarlierTermRecurrence;

/**
 * A122701 a(0)=0, a(n) = 2*a(floor(n/2)) + n - 1 for n &gt; 0.
 * @author Gregory Morse
 */
public class A122701 extends EarlierTermRecurrence {

  /** Construct the sequence. */
  public A122701() {
    super(0, new long[] {0}, (n, a) -> a.apply(n / 2).multiply2().add(n - 1));
  }
}
