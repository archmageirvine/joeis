package irvine.oeis.a365;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;
import irvine.oeis.a126.A126796;

/**
 * A365924 Number of incomplete integer partitions of n, meaning not every number from 0 to n is the sum of some submultiset.
 * @author Gregory Morse
 */
public class A365924 extends Combiner {

  /** Construct the sequence. */
  public A365924() {
    super(0, new A000041(), new A126796(), SUBTRACT);
  }
}
