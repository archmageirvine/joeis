package irvine.oeis.a270;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A270488 Number of ordered ways to write n = x^2 + y*(y+1) + z*(z^2+1), where x, y and z are nonnegative integers.
 * @author Gregory Morse
 */
public class A270488 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A270488() {
    super(0,
      Z::square,
      k -> k.multiply(k.add(1)),
      k -> k.multiply(k.square().add(1)));
  }
}
