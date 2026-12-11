package irvine.oeis.a359;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000045;

/**
 * A359514 Number of compositions (ordered partitions) of n into at most 2 positive Fibonacci numbers (with a single type of 1).
 * @author Gregory Morse
 */
public class A359514 extends FixedPartComposition {

  /** Construct the sequence. */
  public A359514() {
    super(new A000045().skip(2), 2);
  }
}
