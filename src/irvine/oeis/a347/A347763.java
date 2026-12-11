package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000961;

/**
 * A347763 Number of compositions (ordered partitions) of n into at most 3 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347763 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347763() {
    super(new A000961(), 3);
  }
}
