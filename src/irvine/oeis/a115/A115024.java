package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A115024 Natural numbers n such that the number of prime factors of n (counted with multiplicity) is equal to the number of decimal digits of n.
 * @author Gregory Morse
 */
public class A115024 extends FilterSequence {

  /** Construct the sequence. */
  public A115024() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.BIG_OMEGA.z(n).equals(Z.valueOf(Math.max(1, Functions.DIGIT_LENGTH.i(10, n)))));
  }
}
