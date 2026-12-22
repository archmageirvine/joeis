package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.a059.A059057;

/**
 * A123297 Number of permutations of n distinct letters (ABCD...) each of which appears 5 times and having no fixed points.
 * @author Gregory Morse
 */
public class A123297 extends A059057 {

  /** Construct the sequence. */
  public A123297() {
    super();
  }

  @Override
  public Z next() {
    ++mN;
    return f(mN, 5).coeff(0).divide(Functions.FACTORIAL.z(5).pow(mN));
  }
}
