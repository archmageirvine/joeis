package irvine.oeis.a220;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A220501 Number of toothpicks or D-toothpicks added at n-th stage in the structure of A220500.
 * @author Gregory Morse
 */
public class A220501 extends DifferenceSequence {

  /** Construct the sequence. */
  public A220501() {
    super(0, new PrependSequence(new A220500(), 0));
  }
}
