package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a005.A005117;

/**
 * A347777 Number of compositions (ordered partitions) of n into at most 2 squarefree parts.
 * @author Gregory Morse
 */
public class A347777 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347777() {
    super(new A005117(), 2);
  }
}
