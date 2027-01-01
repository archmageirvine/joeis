package irvine.oeis.a286;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;
import irvine.oeis.a001.A001318;

/**
 * A286944 Number of ways to write n as x^2 + 15*y^2 + z*(3z+1)/2, where x and y are nonnegative integers and z is an integer.
 * @author Gregory Morse
 */
public class A286944 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A286944() {
    super(0,
      Z::square,
      k -> k.square().multiply(15),
      new A001318()::a);
  }
}
