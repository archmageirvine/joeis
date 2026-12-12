package irvine.oeis.a347;

import irvine.oeis.FixedPartComposition;
import irvine.oeis.a005.A005117;

/**
 * A347779 Number of compositions (ordered partitions) of n into at most 4 squarefree parts.
 * @author Gregory Morse
 */
public class A347779 extends FixedPartComposition {

  /** Construct the sequence. */
  public A347779() {
    super(new A005117(), 4);
  }
}
