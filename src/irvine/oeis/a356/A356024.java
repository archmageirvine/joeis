package irvine.oeis.a356;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A356024 a(n) is the next higher integer than n whose spelling in US English comes lexicographically later.
 * @author Gregory Morse
 */
public class A356024 extends LambdaSequence {

  private static String name(final long n) {
    return English.SINGLETON.toText(Math.toIntExact(n)).replace(" and ", " ").replace(",", "");
  }

  /** Construct the sequence. */
  public A356024() {
    super(1, n -> {
      final String s = name(n);
      long k = n;
      while (name(++k).compareTo(s) <= 0) {
        // Keep looking.
      }
      return Z.valueOf(k);
    });
  }
}
