package irvine.oeis.a358;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.CompositionParts;
import irvine.oeis.LambdaSequence;

/**
 * A358522 Least number k such that the k-th standard ordered tree has Matula-Goebel number n, i.e., A358506(k) = n.
 * @author Gregory Morse
 */
public class A358522 extends LambdaSequence {

  private static Z least(final Z n) {
    final int[] parts = CompositionParts.primeIndices(n);
    for (int k = 0; k < parts.length; ++k) {
      parts[k] = least(Z.valueOf(parts[k])).intValueExact();
    }
    // With total size fixed, minimize each successive suffix sum.
    Arrays.sort(parts);
    return CompositionParts.rank(CompositionParts.reverse(parts)).add(1);
  }

  /** Construct the sequence. */
  public A358522() {
    super(1, n -> least(Z.valueOf(n)));
  }
}
