package irvine.oeis.a322;

import irvine.oeis.a000.A000567;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322637 Numbers that are sums of consecutive octagonal numbers (A000567).
 * @author Gregory Morse
 */
public class A322637 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322637() {
    super(1, new A000567(), 1, k -> k > 0);
  }
}
