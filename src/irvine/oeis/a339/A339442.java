package irvine.oeis.a339;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000217;

/**
 * A339442 Number of compositions (ordered partitions) of n into an odd number of distinct triangular numbers.
 * @author Gregory Morse
 */
public class A339442 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A339442() {
    super(new A000217().skip(), k -> (k & 1) != 0);
  }
}
