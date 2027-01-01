package irvine.oeis.a381;

import irvine.oeis.Combiner;
import irvine.oeis.a000.A000041;
import irvine.oeis.a383.A383093;

/**
 * A381993 Number of integer partitions of n that cannot be partitioned into constant multisets with a common sum.
 * @author Gregory Morse
 */
public class A381993 extends Combiner {

  /** Construct the sequence. */
  public A381993() {
    super(0, new A000041(), new A383093(), SUBTRACT);
  }
}
