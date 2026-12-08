package irvine.oeis.a182;

import irvine.oeis.DifferenceSequence;
import irvine.oeis.PrependSequence;

/**
 * A182841 Number of toothpicks added at n-th stage in the toothpick structure of A182840.
 * @author Gregory Morse
 */
public class A182841 extends DifferenceSequence {

  /** Construct the sequence. */
  public A182841() {
    super(0, new PrependSequence(new A182840(), 0));
  }
}
