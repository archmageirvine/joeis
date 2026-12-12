package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a005.A005117;

/**
 * A347780 Number of compositions (ordered partitions) of n into at most 5 squarefree parts.
 * @author Gregory Morse
 */
public class A347780 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347780() {
    super(new A005117(), 5);
  }
}
