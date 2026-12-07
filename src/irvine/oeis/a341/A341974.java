package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341974 Number of partitions of n into 3 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341974 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341974() {
    super(6, new PrependSequence(new A000040(), 1), 3, true, false);
  }
}
