package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A343397 Number of ways to write n as 2^x + [y^2/3] + [z^2/4] with x,y,z positive integers, where [.] is the floor function.
 * @author Gregory Morse
 */
public class A343397 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A343397() {
    super(1,
      k -> Z.TWO.pow(k.add(1)),
      k -> k.add(1).square().divide(3),
      k -> k.add(1).square().divide(4));
  }
}
