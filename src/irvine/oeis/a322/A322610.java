package irvine.oeis.a322;

import irvine.oeis.a005.A005448;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322610 Numbers that are sums (of a nonempty sequence) of consecutive centered triangular numbers.
 * @author Gregory Morse
 */
public class A322610 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322610() {
    super(1, new A005448(), 1, k -> k > 0);
  }
}
