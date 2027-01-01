package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A343400 Number of ways to write n as 3^x + [y^2/3] + [z^2/4], where [.] is the floor function, x is a nonnegative integer, and y and z are positive integers.
 * @author Gregory Morse
 */
public class A343400 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A343400() {
    super(1,
      k -> Z.THREE.pow(k),
      k -> k.add(1).square().divide(3),
      k -> k.add(1).square().divide(4));
  }
}
