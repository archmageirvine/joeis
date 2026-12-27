package irvine.oeis.a329;

import irvine.oeis.a005.A005900;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A329072 Numbers that are sums of one or more consecutive octahedral numbers (A005900).
 * @author Gregory Morse
 */
public class A329072 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A329072() {
    super(1, new A005900(), 1, k -> k > 0);
  }
}
