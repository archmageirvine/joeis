package irvine.oeis.a367;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.CongruencePermutation;

/**
 * A367290 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, a(n) and a(n+1) are congruent modulo the n-th prime number, and the least value not yet in the sequence appears as soon as possible.
 * @author Gregory Morse
 */
public class A367290 extends CongruencePermutation {

  /** Construct the sequence. */
  public A367290() {
    super(1);
  }

  @Override
  protected Z modulus(final long n) {
    return Functions.PRIME.z(n - 1);
  }
}
