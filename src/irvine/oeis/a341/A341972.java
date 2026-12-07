package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341972 Number of partitions of n into 10 primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341972 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341972() {
    super(10, new PrependSequence(new A000040(), 1), 10, false, false);
  }
}
