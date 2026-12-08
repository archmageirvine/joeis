package irvine.oeis.a182;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A182839 Number of toothpicks and D-toothpicks added at n-th stage to the H-toothpick structure of A182838.
 * @author Gregory Morse
 */
public class A182839 extends DifferenceSequence {

  /** Construct the sequence. */
  public A182839() {
    super(0, new PrependSequence(new A182838(), 0));
  }
}
