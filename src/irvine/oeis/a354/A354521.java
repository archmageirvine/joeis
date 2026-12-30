package irvine.oeis.a354;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.a231.A231169;
import irvine.util.string.English;

/**
 * A354521 a(n) is the position of the first letter in the US English name of n that can also be found in the English name of n+1.
 * @author Gregory Morse
 */
public class A354521 extends LambdaSequence {

  /** Construct the sequence. */
  public A354521() {
    super(0, n -> {
      final String name = English.SINGLETON.toRawText(Math.toIntExact(n));
      final int mask = A231169.mask(Math.toIntExact(n + 1));
      for (int k = 0; k < name.length(); ++k) {
        if ((mask & (1 << (name.charAt(k) - 'a'))) != 0) {
          return Z.valueOf(k + 1);
        }
      }
      return Z.ZERO;
    });
  }
}
