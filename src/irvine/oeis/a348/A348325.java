package irvine.oeis.a348;

import irvine.oeis.DistinctPartCompositions;
import irvine.oeis.a000.A000040;

/**
 * A348325 Number of compositions (ordered partitions) of n into two or more distinct primes.
 * @author Gregory Morse
 */
public class A348325 extends DistinctPartCompositions {

  /** Construct the sequence. */
  public A348325() {
    super(new A000040(), k -> k >= 2);
  }
}
