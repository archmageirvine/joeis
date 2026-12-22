package irvine.oeis.a174;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A174891 All positive numbers except those that are the product of an odd number of distinct primes.
 * @author Gregory Morse
 */
public class A174891 extends FilterSequence {

  /** Construct the sequence. */
  public A174891() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.MOBIUS.z(n).compareTo(Z.valueOf(0)) >= 0);
  }
}
