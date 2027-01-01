package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A270533 Number of ordered ways to write n = x^4 + x^3 + y^2 + z*(3z-1)/2, where x and y are nonnegative integers, and z is an integer.
 * @author Gregory Morse
 */
public class A270533 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270533() {
    super(0,
      k -> k.pow(3).multiply(k.add(1)),
      Z::square,
      new A001318()::a);
  }
}
