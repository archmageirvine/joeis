package irvine.oeis.a322;

import irvine.oeis.a000.A000292;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322468 Numbers that are sums of consecutive tetrahedral numbers.
 * @author Gregory Morse
 */
public class A322468 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322468() {
    super(1, new A000292(), 1, k -> k > 0);
  }
}
