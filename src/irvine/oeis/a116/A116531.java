package irvine.oeis.a116;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A116531 Number of letters in common in the US English names for the numbers n and n+1.
 * @author Gregory Morse
 */
public class A116531 extends LambdaSequence {

  /** Construct the sequence. */
  public A116531() {
    super(0, n -> {
      final int[] counts = new int[26];
      English.SINGLETON.toRawText(Math.toIntExact(n)).chars().forEach(c -> ++counts[c - 'a']);
      final String next = English.SINGLETON.toRawText(Math.toIntExact(n + 1));
      int common = 0;
      for (int k = 0; k < next.length(); ++k) {
        if (--counts[next.charAt(k) - 'a'] >= 0) {
          ++common;
        }
      }
      return Z.valueOf(common);
    });
  }
}
