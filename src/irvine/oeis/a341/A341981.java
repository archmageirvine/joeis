package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341981 Number of partitions of n into 10 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341981 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341981() {
    super(101, new PrependSequence(new A000040(), 1), 10, true, false);
  }
}
