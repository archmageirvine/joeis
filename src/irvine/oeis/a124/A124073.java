package irvine.oeis.a124;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a059.A059057;

/**
 * A124073 Number of permutations of n distinct letters (ABCD...) each of which appears 4 times with one fixed point.
 * @author Gregory Morse
 */
public class A124073 extends A059057 {

  /** Construct the sequence. */
  public A124073() {
    setOffset(1);
    mN = 0;
  }

  @Override
  public Z next() {
    ++mN;
    return f(mN, 4).coeff(1).divide(Functions.FACTORIAL.z(4).pow(mN));
  }
}
