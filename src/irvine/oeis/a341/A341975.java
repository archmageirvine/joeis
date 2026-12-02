package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341975 Number of partitions of n into 4 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341975 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341975() {
    super(11, new PrependSequence(new A000040(), 1), 4, true, false);
  }
}
