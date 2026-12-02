package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341979 Number of partitions of n into 8 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341979 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341979() {
    super(59, new PrependSequence(new A000040(), 1), 8, true, false);
  }
}
