package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A270559 Number of ordered ways to write n as x^4 + x^3 + y^2 + z*(z+1)/2, where x, y and z are integers with x nonzero, y nonnegative and z positive.
 * @author Gregory Morse
 */
public class A270559 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270559() {
    super(1, k -> k.divide2().add(1).pow(3).multiply(k.divide2().add(k.isEven() ? 0 : 2)), Z::square, k -> Functions.TRIANGULAR.z(k.add(1)));
  }
}
