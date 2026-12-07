package irvine.oeis.a134;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A134454 Numbers m such that the digital root in balanced ternary representation equals +1.
 * @author Gregory Morse
 */
public class A134454 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A134454() {
    super(1, 0, new A134452(), Z.ONE);
  }
}
