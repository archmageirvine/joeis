package irvine.oeis.a110;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A110748 Form triangle shown below, in which the n-th row contains n terms of an arithmetic progression with first term 1 and common difference n. Then a(n) = terms of the n-th row (mod 10), concatenated.
 * @author Gregory Morse
 */
public class A110748 extends LambdaSequence {

  /** Construct the sequence. */
  public A110748() {
    super(1, n -> {
      final StringBuilder sb = new StringBuilder();
      for (long k = 0; k < n; ++k) {
        sb.append((1 + k * n) % 10);
      }
      return new Z(sb.toString());
    });
  }
}
