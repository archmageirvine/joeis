package irvine.oeis.a339;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000040;

/**
 * A339432 Number of compositions (ordered partitions) of n into an even number of distinct primes.
 * @author Gregory Morse
 */
public class A339432 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A339432() {
    super(new A000040(), k -> (k & 1) == 0);
  }
}
