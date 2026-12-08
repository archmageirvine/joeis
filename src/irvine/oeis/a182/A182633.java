package irvine.oeis.a182;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A182633 Number of toothpicks added at n-th stage in the toothpick structure of A182632.
 * @author Gregory Morse
 */
public class A182633 extends DifferenceSequence {

  /** Construct the sequence. */
  public A182633() {
    super(0, new PrependSequence(new A182632(), 0));
  }
}
