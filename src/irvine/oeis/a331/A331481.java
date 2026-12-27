package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A331481 Position of the first letter of n-th (in English) in the alphabet.
 * @author Gregory Morse
 */
public class A331481 extends LambdaSequence {

  /** Construct the sequence. */
  public A331481() {
    super(0, n -> Z.valueOf((n == 0 ? "zeroth" : English.SINGLETON.toOrdinalText(Math.toIntExact(n))).charAt(0) - 'a' + 1));
  }
}
