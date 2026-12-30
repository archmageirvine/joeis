package irvine.oeis.a360;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a242.A242095;

/**
 * A360664 Number of inequivalent n X n matrices using exactly n different symbols, where equivalence means permutations of rows or columns or the symbol set.
 * @author Gregory Morse
 */
public class A360664 extends LambdaSequence {

  /** Construct the sequence. */
  public A360664() {
    super(0, n -> {
      final int k = Math.toIntExact(n);
      return k == 0 ? Z.ONE : A242095.count(k, k, k).subtract(A242095.count(k, k, k - 1));
    });
  }
}
