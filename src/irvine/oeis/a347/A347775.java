package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000961;

/**
 * A347775 Number of compositions (ordered partitions) of n into at most 5 prime powers (including 1).
 * @author Gregory Morse
 */
public class A347775 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347775() {
    super(new A000961(), 5);
  }
}
