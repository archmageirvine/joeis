package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341976 Number of partitions of n into 5 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341976 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341976() {
    super(18, new PrependSequence(new A000040(), 1), 5, true, false);
  }
}
