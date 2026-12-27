package irvine.oeis.a135;

import irvine.oeis.a001.A001358;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A135363 Sums of two or more consecutive semiprimes.
 * @author Gregory Morse
 */
public class A135363 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A135363() {
    super(1, new A001358(), 2, k -> k > 0);
  }
}
