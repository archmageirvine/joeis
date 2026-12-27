package irvine.oeis.a322;

import irvine.oeis.a000.A000566;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322636 Numbers that are sums of consecutive heptagonal numbers (A000566).
 * @author Gregory Morse
 */
public class A322636 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322636() {
    super(1, new A000566(), 1, k -> k > 0);
  }
}
