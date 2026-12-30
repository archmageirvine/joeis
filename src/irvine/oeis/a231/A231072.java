package irvine.oeis.a231;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A231072 Number of words in English spelling of n.
 * @author Gregory Morse
 */
public class A231072 extends LambdaSequence {

  static int words(final int n) {
    return English.SINGLETON.toText(n).replace(" and", "").split("[ -]+").length;
  }

  /** Construct the sequence. */
  public A231072() {
    super(0, n -> Z.valueOf(words(Math.toIntExact(n))));
  }
}
