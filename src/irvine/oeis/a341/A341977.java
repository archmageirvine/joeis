package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341977 Number of partitions of n into 6 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341977 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341977() {
    super(29, new PrependSequence(new A000040(), 1), 6, true, false);
  }
}
