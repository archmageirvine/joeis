package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000961;

/**
 * A347764 Number of compositions (ordered partitions) of n into at most 4 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347764 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347764() {
    super(new A000961(), 4);
  }
}
