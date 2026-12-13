package irvine.oeis.a113;

import irvine.oeis.FixedPointPositionSequence;
import irvine.oeis.a111.A111273;

/**
 * A113659 Numbers n such that A111273(n) = n.
 * @author Gregory Morse
 */
public class A113659 extends FixedPointPositionSequence {

  /** Construct the sequence. */
  public A113659() {
    super(1, new A111273(), 1);
  }
}
