package irvine.oeis.a091;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A091979 Number of odd proper distinct prime divisors of n. That is, the number of odd distinct prime divisors of n that are less than n.
 * @author Gregory Morse
 */
public class A091979 extends LambdaSequence {

  /** Construct the sequence. */
  public A091979() {
    super(1, n -> Functions.OMEGA.z(n).subtract((n & 1) == 0 || Z.valueOf(n).isProbablePrime() ? 1 : 0));
  }
}
