package irvine.oeis.a336;

import java.util.Arrays;

import irvine.math.z.Z;

/**
 * A336869 Number of divisors d of n! with distinct prime multiplicities such that the quotient n!/d also has distinct prime multiplicities.
 * @author Gregory Morse
 */
public class A336869 extends A336939 {

  @Override
  public Z next() {
    return Arrays.stream(nextRow()).reduce(Z.ZERO, Z::add);
  }
}
