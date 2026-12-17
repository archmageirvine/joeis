package irvine.oeis.a143;

import irvine.math.function.Functions;
import irvine.oeis.base.DivisiblePrefixes;

/**
 * A143867 a(n) is the number of n-digit integers in which the first k digits are divisible by k-th prime. Leading zeros are not allowed.
 * @author Georg Fischer
 */
public class A143867 extends DivisiblePrefixes {

  /** Construct the sequence. */
  public A143867() {
    super(Functions.PRIME::z, Mode.COUNT);
  }
}
