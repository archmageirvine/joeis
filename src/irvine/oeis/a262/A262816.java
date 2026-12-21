package irvine.oeis.a262;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A262816 Number of ordered ways to write n as x^3 + y^2 + z*(3*z-1)/2, where x and y are nonnegative integers, and z is a nonzero integer.
 * @author Gregory Morse
 */
public class A262816 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A262816() {
    super(1, k -> k.pow(3), Z::square, k -> Functions.PENTAGONAL.z(k.isEven() ? k.divide2().add(1) : k.add(1).divide2().negate()));
  }
}
