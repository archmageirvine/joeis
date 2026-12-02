package irvine.oeis.a341;

import irvine.oeis.FixedPartPartition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A341947 Number of partitions of n into 4 primes (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A341947 extends FixedPartPartition {

  /** Construct the sequence. */
  public A341947() {
    super(4, new PrependSequence(new A000040(), 1), 4, false, false);
  }
}
