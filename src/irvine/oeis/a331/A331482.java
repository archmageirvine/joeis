package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.Dutch;

/**
 * A331482 Position of the first letter of n (in Dutch) in the alphabet.
 * @author Gregory Morse
 */
public class A331482 extends LambdaSequence {

  /** Construct the sequence. */
  public A331482() {
    super(0, n -> Z.valueOf(Dutch.SINGLETON.toText(Math.toIntExact(n)).charAt(0) - 'a' + 1));
  }
}
