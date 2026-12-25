package irvine.oeis.a089;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A089066 Number of distinct classes of permutations of length n under reversal, rotation and complement to n+1.
 * @author Gregory Morse
 */
public class A089066 extends LambdaSequence {

  /**
   * Count tone rows of the given length up to the standard equivalences.
   * @param n number of tones
   * @return equivalence class count
   */
  public static Z count(final long n) {
    if (n < 3) {
      return Z.ONE;
    }
    final Z fixed = (n & 1) == 0 ? Functions.MULTIFACTORIAL.z(n - 2).multiply(n / 2 + 1)
      : Functions.MULTIFACTORIAL.z(n - 1);
    return Functions.FACTORIAL.z(n - 1).add(fixed).shiftRight(2);
  }

  /** Construct the sequence. */
  public A089066() {
    super(1, A089066::count);
  }
}
