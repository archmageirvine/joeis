package irvine.oeis.a322;

import irvine.oeis.a002.A002412;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322651 Numbers that are sums of one or more consecutive hexagonal pyramidal numbers (A002412).
 * @author Gregory Morse
 */
public class A322651 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322651() {
    super(1, new A002412(), 1, k -> k > 0);
  }
}
