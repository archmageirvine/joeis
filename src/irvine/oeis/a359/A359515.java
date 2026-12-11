package irvine.oeis.a359;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000045;

/**
 * A359515 Number of compositions (ordered partitions) of n into at most 3 positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A359515 extends FixedPartComposition {

  /** Construct the sequence. */
  public A359515() {
    super(new A000045().skip(2), 3);
  }
}
