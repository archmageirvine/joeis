package irvine.oeis.a322;

import irvine.oeis.a001.A001844;
import irvine.oeis.recur.ConsecutiveSumValues;

/**
 * A322611 Numbers that are sums (of a nonempty sequence) of consecutive centered square numbers.
 * @author Gregory Morse
 */
public class A322611 extends ConsecutiveSumValues {

  /** Construct the sequence. */
  public A322611() {
    super(1, new A001844(), 1, k -> k > 0);
  }
}
