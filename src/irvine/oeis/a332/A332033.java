package irvine.oeis.a332;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a001.A001097;

/**
 * A332033 Number of compositions (ordered partitions) of n into distinct twin primes.
 * @author Gregory Morse
 */
public class A332033 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A332033() {
    super(new A001097());
  }
}
