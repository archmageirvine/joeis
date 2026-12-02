package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341980 Number of partitions of n into 9 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341980 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341980() {
    super(78, new PrependSequence(new A000040(), 1), 9, true, false);
  }
}
