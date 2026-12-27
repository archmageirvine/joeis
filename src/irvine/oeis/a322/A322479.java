package irvine.oeis.a322;

import irvine.oeis.a000.A000330;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322479 Numbers that are sums of consecutive square pyramidal numbers.
 * @author Gregory Morse
 */
public class A322479 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322479() {
    super(1, new A000330(), 1, k -> k > 0);
  }
}
