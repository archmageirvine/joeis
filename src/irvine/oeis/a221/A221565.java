package irvine.oeis.a221;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a220.A220512;

/**
 * A221565 Number of toothpicks or D-toothpicks added at n-th stage to the structure of A220512.
 * @author Gregory Morse
 */
public class A221565 extends DifferenceSequence {

  /** Construct the sequence. */
  public A221565() {
    super(0, new PrependSequence(new A220512(), 0));
  }
}
