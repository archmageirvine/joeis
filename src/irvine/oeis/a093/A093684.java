package irvine.oeis.a093;

import irvine.math.z.Z;
import irvine.oeis.a000.A000142;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A093684 In binary representation: number of occurrences of n in n!.
 * @author Gregory Morse
 */
public class A093684 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A093684() {
    super(1, new A000142().skip(1), (k, n) -> {
      final String s = n.toString(2);
      final String pattern = Integer.toBinaryString(k);
      long count = 0;
      for (int j = s.indexOf(pattern); j >= 0; j = s.indexOf(pattern, j + 1)) {
        ++count;
      }
      return Z.valueOf(count);
    });
  }
}
