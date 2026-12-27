package irvine.oeis.a361;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A361746 Number of occurrences of the most frequently occurring letter(s) in US English name of n.
 * @author Gregory Morse
 */
public class A361746 extends LambdaSequence {

  /** Construct the sequence. */
  public A361746() {
    super(0, n -> {
      final int[] counts = new int[26];
      int max = 0;
      for (final char c : English.SINGLETON.toRawText(Math.toIntExact(n)).toCharArray()) {
        max = Math.max(max, ++counts[c - 'a']);
      }
      return Z.valueOf(max);
    });
  }
}
