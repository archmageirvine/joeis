package irvine.oeis.a334;

import irvine.oeis.a000.A000680;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A334776 Total number of peaks in all permutations of 2 indistinguishable copies of 1..n.
 * @author Gregory Morse
 */
public class A334776 extends PairTransformSequence {

  /** Construct the sequence. */
  public A334776() {
    super(1, new A334777(), new A000680().skip(1), (n, u, v) -> u.subtract(v));
  }
}
