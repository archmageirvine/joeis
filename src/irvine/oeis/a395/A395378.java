package irvine.oeis.a395;

import irvine.oeis.recur.LinearRecurrence;

/**
 * A395378 Numbers that are sums of two positive cubes in two or more ways corresponding to the Pell-type equation X^2 - 3*Y^2 = 56862.
 * @author Gregory Morse
 */
public class A395378 extends LinearRecurrence {

  /** Construct the sequence. */
  public A395378() {
    super(1, new long[] {-1, 2716, -37830, 2716}, new long[] {14329224, 19874633688L, 53433260748504L, 144372917704362984L});
  }
}
