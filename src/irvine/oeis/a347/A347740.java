package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000040;

/**
 * A347740 Number of compositions (ordered partitions) of n into at most 3 prime parts.
 * @author Gregory Morse
 */
public class A347740 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347740() {
    super(new A000040(), 3);
  }
}
