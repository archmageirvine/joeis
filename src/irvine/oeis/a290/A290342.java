package irvine.oeis.a290;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A290342 Number of ways to write n as x^2 + 2*y^2 + z*(z+1)/2, where x is a nonnegative integer, and y and z are positive integers.
 * @author Gregory Morse
 */
public class A290342 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A290342() {
    super(0,
      Z::square,
      k -> k.add(1).square().multiply2(),
      k -> Functions.TRIANGULAR.z(k.add(1)));
  }
}
