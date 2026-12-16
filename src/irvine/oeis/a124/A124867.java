package irvine.oeis.a124;

import irvine.oeis.FixedSubsetSums;
import irvine.oeis.a000.A000040;

/**
 * A124867 Numbers that are the sum of 3 distinct primes.
 * @author Gregory Morse
 */
public class A124867 extends FixedSubsetSums {

  /** Construct the sequence. */
  public A124867() {
    super(1, new A000040(), 3);
  }
}
