package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341978 Number of partitions of n into 7 distinct primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341978 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341978() {
    super(42, new PrependSequence(new A000040(), 1), 7, true, false);
  }
}
