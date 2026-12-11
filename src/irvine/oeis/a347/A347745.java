package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.PrependSequence;
import irvine.oeis.a000.A000040;

/**
 * A347745 Number of compositions (ordered partitions) of n into at most 3 noncomposite parts.
 * @author Gregory Morse
 */
public class A347745 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347745() {
    super(new PrependSequence(new A000040(), 1), 3);
  }
}
