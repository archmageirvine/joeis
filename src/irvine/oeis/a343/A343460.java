package irvine.oeis.a343;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A343460 Number of ways to write n as x^6 + y^3 + z*(3*z+1)/2 + 2^k, where x and y are nonnegative integers, z is an integer and k is a positive integer.
 * @author Gregory Morse
 */
public class A343460 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A343460() {
    super(1,
      k -> k.pow(6),
      k -> k.pow(3),
      new A001318()::a,
      k -> Z.TWO.pow(k.add(1)));
  }
}
