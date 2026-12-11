package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a000.A000040;

/**
 * A347742 Number of compositions (ordered partitions) of n into at most 5 prime parts.
 * @author Gregory Morse
 */
public class A347742 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347742() {
    super(new A000040(), 5);
  }
}
