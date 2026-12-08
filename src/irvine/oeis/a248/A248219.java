package irvine.oeis.a248;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A248219 Indices where A248218(n) = 1.
 * @author Gregory Morse
 */
public class A248219 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A248219() {
    super(1, 1, new A248218(), Z.valueOf(1));
  }
}
