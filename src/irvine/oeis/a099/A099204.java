package irvine.oeis.a099;

import java.util.function.LongFunction;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A099204 A variation on Flavius's sieve (A000960): Start with the natural numbers; at the k-th sieving step, remove every p-th term of the sequence remaining after the (k-1)-st sieving step, where p is the k-th prime; iterate.
 * @author Gregory Morse
 */
public class A099204 extends LambdaSequence {

  /** Construct the sequence. */
  public A099204() {
    super(1, n -> survivor(n, Functions.PRIME::z));
  }

  /**
   * Undo deletions at a strictly increasing sequence of step sizes.
   * @param n one-based position among survivors
   * @param steps step sizes indexed from one
   * @return original position
   */
  public static Z survivor(final long n, final LongFunction<Z> steps) {
    long k = 1;
    while (steps.apply(k).compareTo(Z.valueOf(n)) <= 0) {
      ++k;
    }
    Z index = Z.valueOf(n - 1);
    while (--k > 0) {
      index = index.add(index.divide(steps.apply(k).subtract(1)));
    }
    return index.add(1);
  }
}
