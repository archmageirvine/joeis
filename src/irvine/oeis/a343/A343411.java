package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A343411 Number of ways to write n as x^3 + [y^3/2] + [z^3/3] + 2^w, where [.] is the floor function, x,y,z are positive integers, and w is a nonnegative integer.
 * @author Gregory Morse
 */
public class A343411 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A343411() {
    super(1,
      k -> k.add(1).pow(3),
      k -> k.add(1).pow(3).divide2(),
      k -> k.add(1).pow(3).divide(3),
      k -> Z.TWO.pow(k));
  }
}
