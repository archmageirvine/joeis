package irvine.oeis.a322;

import irvine.oeis.a002.A002413;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322652 Numbers that are sums of one or more consecutive heptagonal pyramidal numbers (A002413).
 * @author Gregory Morse
 */
public class A322652 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322652() {
    super(1, new A002413(), 1, k -> k > 0);
  }
}
