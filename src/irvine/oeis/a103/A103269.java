package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A103269 Apply the tribonacci morphism 1 -&gt; {1, 2}, 2 -&gt; {1, 3}, 3 -&gt; {1} n times to 1, and concatenate the resulting string.
 * @author Gregory Morse
 */
public class A103269 extends Sequence0 {

  private String mWord;

  protected A103269(final String seed) {
    mWord = seed;
  }

  /** Construct the sequence. */
  public A103269() {
    this("1");
  }

  @Override
  public Z next() {
    final Z res = new Z(mWord);
    final StringBuilder next = new StringBuilder();
    for (int k = 0; k < mWord.length(); ++k) {
      final char c = mWord.charAt(k);
      next.append('1');
      if (c != '3') {
        next.append((char) (c + 1));
      }
    }
    mWord = next.toString();
    return res;
  }
}
