package irvine.oeis.a371;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A371510 Number of swaps needed to bubble-sort the US English name of n.
 * @author Gregory Morse
 */
public class A371510 extends LambdaSequence {

  /** Construct the sequence. */
  public A371510() {
    super(0, n -> {
      final String s = English.SINGLETON.toRawText(Math.toIntExact(n));
      int count = 0;
      for (int k = 1; k < s.length(); ++k) {
        for (int j = 0; j < k; ++j) {
          if (s.charAt(j) > s.charAt(k)) {
            ++count;
          }
        }
      }
      return Z.valueOf(count);
    });
  }
}
