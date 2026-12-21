package irvine.oeis.a263;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.SumRepresentationSequence;

/**
 * A263998 Number of ordered ways to write n as x^2 + 2*y^2 + p*(p+d)/2, where x and y are nonnegative integers, d is 1 or -1, and p is prime.
 * @author Gregory Morse
 */
public class A263998 extends SumRepresentationSequence {

  /** Construct the sequence. */
  public A263998() {
    super(1, Z::square, k -> k.square().multiply2(), k -> Functions.TRIANGULAR.z(Functions.PRIME.z(k.divide2().add(1)).subtract(k.isEven() ? 1 : 0)));
  }
}
