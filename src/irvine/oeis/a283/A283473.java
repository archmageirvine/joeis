package irvine.oeis.a283;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A283473 Numbers n for which A004001(n) = A283470(n).
 * @author Gregory Morse
 */
public class A283473 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A283473() {
    super(1, 1, new A283472(), Z::isZero);
  }
}
