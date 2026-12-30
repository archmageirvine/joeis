package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A321971 a(n) is the number of distinct arrangements of the letters in the English word for n.
 * @author Gregory Morse
 */
public class A321971 extends LambdaSequence {

  /** Construct the sequence. */
  public A321971() {
    super(1, n -> {
      final int[] counts = new int[26];
      final String name = English.SINGLETON.toRawText(Math.toIntExact(n));
      name.chars().forEach(c -> ++counts[c - 'a']);
      Z res = Functions.FACTORIAL.z(name.length());
      for (final int count : counts) {
        res = res.divide(Functions.FACTORIAL.z(count));
      }
      return res;
    });
  }
}
