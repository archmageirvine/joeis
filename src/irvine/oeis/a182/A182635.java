package irvine.oeis.a182;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A182635 Number of toothpicks added at n-th stage to the toothpick structure of A182634.
 * @author Gregory Morse
 */
public class A182635 extends DifferenceSequence {

  /** Construct the sequence. */
  public A182635() {
    super(0, new PrependSequence(new A182634(), 0));
  }
}
