package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A347760 Number of compositions (ordered partitions) of n into at most 5 prime parts (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A347760 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347760() {
    super(new PrependSequence(new A000040(), 1), 5);
  }
}
