package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A270469 Number of ordered ways to write n = x^3 + y*(y+1) + z*(3*z+2), where x and y are nonnegative integers and z is a nonzero integer.
 * @author Gregory Morse
 */
public class A270469 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270469() {
    super(1,
      k -> k.pow(3),
      k -> k.multiply(k.add(1)),
      k -> {
        final Z m = k.add(1).add(1).divide2();
        return m.multiply(m.multiply(3).add(k.add(1).isEven() ? 2 : -2));
      });
  }
}
