package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A191784 Number of e's in the English name of the n-th odd number.
 * @author Gregory Morse
 */
public class A191784 extends LambdaSequence {

  /** Construct the sequence. */
  public A191784() {
    super(1, n -> Z.valueOf(English.SINGLETON.toRawText(Math.toIntExact(2 * n - 1)).chars().filter(c -> c == 'e').count()));
  }
}
