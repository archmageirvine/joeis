package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A280153 Number of ways to write n as x^3 + 2*y^3 + z^2 + 4^k, where x is a positive integer and y,z,k are nonnegative integers.
 * @author Gregory Morse
 */
public class A280153 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A280153() {
    super(1, k -> k.add(1).pow(3), k -> k.pow(3).multiply(2), k -> k.square(), k -> Z.FOUR.pow(k));
  }
}
