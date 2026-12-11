package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a005.A005117;

/**
 * A347783 Number of compositions (ordered partitions) of n into at most 6 squarefree parts.
 * @author Gregory Morse
 */
public class A347783 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347783() {
    super(new A005117(), 6);
  }
}
