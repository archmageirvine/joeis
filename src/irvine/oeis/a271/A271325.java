package irvine.oeis.a271;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A271325 Number of ordered ways to write n as x^3 + y^2 + z*(3z+1), where x, y and z are integers with x positive and y nonnegative.
 * @author Gregory Morse
 */
public class A271325 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A271325() {
    super(1, k -> k.add(1).pow(3), Z::square, k -> Functions.PENTAGONAL.z(k.isEven() ? k.divide2().negate() : k.add(1).divide2()).multiply2());
  }
}
