package irvine.oeis.a165;

import java.text.Normalizer;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.Spanish;

/**
 * A165948 Base-10 encoding of the Spanish name of n with one digit per letter as on a touch-tone telephone.
 * @author Gregory Morse
 */
public class A165948 extends LambdaSequence {

  /** Construct the sequence. */
  public A165948() {
    super(0, n -> {
      final String name = Normalizer.normalize(Spanish.SINGLETON.toRawText(Math.toIntExact(n)), Normalizer.Form.NFD);
      Z result = Z.ZERO;
      for (int k = 0; k < name.length(); ++k) {
        final char c = name.charAt(k);
        if (c >= 'a' && c <= 'z') {
          result = result.multiply(10).add("22233344455566677778889999".charAt(c - 'a') - '0');
        }
      }
      return result;
    });
  }
}
