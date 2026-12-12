package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A347761 Number of compositions (ordered partitions) of n into at most 6 prime parts (counting 1 as a prime).
 * @author Gregory Morse
 */
public class A347761 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347761() {
    super(new PrependSequence(new A000040(), 1), 6);
  }
}
