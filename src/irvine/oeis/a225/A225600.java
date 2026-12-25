package irvine.oeis.a225;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a220.A220517;

/**
 * A225600 Toothpick sequence related to integer partitions (see Comments lines for definition).
 * @author Gregory Morse
 */
public class A225600 extends PartialSumSequence {

  /** Construct the sequence. */
  public A225600() {
    super(0, new A220517().prepend(0));
  }
}
