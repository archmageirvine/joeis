package irvine.oeis.a075;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A075854 Smallest integer composed of digits 1..n such that no subsequence is repeated and every possible subsequence of length 2 appears.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A075854 extends FiniteSequence {

  // Concatenate the Lyndon words of lengths dividing 2 to form the
  // lexicographically first de Bruijn cycle, then close it with a 1.
  private static Z least(final int n) {
    final StringBuilder sb = new StringBuilder();
    for (int i = 1; i <= n; ++i) {
      sb.append(i);
      for (int j = i + 1; j <= n; ++j) {
        sb.append(i).append(j);
      }
    }
    return new Z(sb.append(1).toString());
  }

  /** Construct the sequence. */
  public A075854() {
    super(1, FINITE, IntStream.rangeClosed(1, 9).mapToObj(A075854::least).toArray(Z[]::new));
  }
}
