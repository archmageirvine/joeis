package irvine.oeis.a344;

import irvine.oeis.a342.A342910;
import irvine.oeis.base.BinaryWordPositionSequence;

/**
 * A344155 Numbers k such that the k-th word in A342910 ends with 1.
 * @author Gregory Morse
 */
public class A344155 extends BinaryWordPositionSequence {

  /** Construct the sequence. */
  public A344155() {
    super(A342910.words(), Condition.END_ONE);
  }
}
