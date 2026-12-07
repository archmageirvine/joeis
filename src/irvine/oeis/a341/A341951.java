package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341951 Number of partitions of n into 8 primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341951 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341951() {
    super(8, new PrependSequence(new A000040(), 1), 8, false, false);
  }
}
