package irvine.oeis.a339;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000290;

/**
 * A339431 Number of compositions (ordered partitions) of n into an odd number of distinct squares.
 * @author Gregory Morse
 */
public class A339431 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A339431() {
    super(new A000290().skip(), k -> (k & 1) != 0);
  }
}
