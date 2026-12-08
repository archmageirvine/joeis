package irvine.oeis.a358;

import irvine.math.z.Z;
import irvine.oeis.DifferenceSequence;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a046.A046660;

/**
 * A358817 Numbers k such that A046660(k) = A046660(k+1).
 * @author Gregory Morse
 */
public class A358817 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A358817() {
    super(1, 1, new DifferenceSequence(new A046660()), Z::isZero);
  }
}
