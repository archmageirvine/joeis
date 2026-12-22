package irvine.oeis.a390;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A390278 All positive numbers except those that are the product of an even number of distinct primes (including 1).
 * @author Gregory Morse
 */
public class A390278 extends FilterSequence {

  /** Construct the sequence. */
  public A390278() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.MOBIUS.z(n).compareTo(Z.valueOf(0)) <= 0);
  }
}
