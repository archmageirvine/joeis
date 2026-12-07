package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341719 Number of partitions of n into 9 primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341719 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341719() {
    super(9, new PrependSequence(new A000040(), 1), 9, false, false);
  }
}
