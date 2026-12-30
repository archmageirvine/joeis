package irvine.oeis.a085;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;
import irvine.oeis.a056.A056866;

/**
 * A085736 Numbers n such that all groups of order n are solvable.
 * @author Gregory Morse
 */
public class A085736 extends ComplementSequence {

  /** Construct the sequence. */
  public A085736() {
    super(1, Z.ONE, new A056866());
  }
}
