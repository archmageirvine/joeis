package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A280356 Number of ways to write n as x^4 + y^3 + z^2 + 2^k, where x,y,z are nonnegative integers and k is a positive integer.
 * @author Gregory Morse
 */
public class A280356 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A280356() {
    super(1,
      k -> k.pow(4),
      k -> k.pow(3),
      Z::square,
      k -> Z.TWO.pow(k.add(1)));
  }
}
