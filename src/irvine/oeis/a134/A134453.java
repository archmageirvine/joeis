package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A134453 Numbers m such that the digital root in balanced ternary representation equals -1.
 * @author Gregory Morse
 */
public class A134453 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A134453() {
    super(1, 0, new A134452(), Z.NEG_ONE);
  }
}
