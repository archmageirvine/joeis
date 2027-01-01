package irvine.oeis.a390;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A390557 Numbers whose square is a bi-unitary abundant number.
 * @author Gregory Morse
 */
public class A390557 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A390557() {
    super(1, 1, new A390554(), (k, n) -> n.compareTo(Z.valueOf(k).square().multiply2()) > 0);
  }
}
