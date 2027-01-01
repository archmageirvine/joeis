package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A270516 Number of ordered ways to write n = x^3*(x+1) + y*(y+1)/2 + z*(3z+2), where x and y are nonnegative integers, and z is an integer.
 * @author Gregory Morse
 */
public class A270516 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270516() {
    super(0,
      k -> k.pow(3).multiply(k.add(1)),
      Functions.TRIANGULAR::z,
      k -> {
        final Z m = k.add(1).divide2();
        return m.multiply(m.multiply(3).add(k.isEven() ? 2 : -2));
      });
  }
}
