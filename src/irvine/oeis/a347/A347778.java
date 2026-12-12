package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a005.A005117;

/**
 * A347778 Number of compositions (ordered partitions) of n into at most 3 squarefree parts.
 * @author Gregory Morse
 */
public class A347778 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347778() {
    super(new A005117(), 3);
  }
}
