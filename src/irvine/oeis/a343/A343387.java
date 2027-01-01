package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A343387 Number of ways to write n as x^2 + [y^2/2] + [z^4/8], where [.] is the floor function, x is a nonnegative integer, and y and z are positive integers.
 * @author Gregory Morse
 */
public class A343387 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A343387() {
    super(0,
      Z::square,
      k -> k.add(1).square().divide2(),
      k -> k.add(1).pow(4).divide(8));
  }
}
