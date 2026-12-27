package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.French;

/**
 * A331498 Position of the first letter of n (in French) in the alphabet.
 * @author Gregory Morse
 */
public class A331498 extends LambdaSequence {

  /** Construct the sequence. */
  public A331498() {
    super(0, n -> Z.valueOf(French.SINGLETON.toText(Math.toIntExact(n)).charAt(0) - 'a' + 1));
  }
}
