package irvine.oeis.a102;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.util.string.English;

/**
 * A102082 Number of times the n-th letter in an infinitely repeating English alphabet appears in the US English name for the number n.
 * @author Gregory Morse
 */
public class A102082 extends LambdaSequence {

  /** Construct the sequence. */
  public A102082() {
    super(0, n -> n == 0 ? Z.ZERO : Z.valueOf(English.SINGLETON.toRawText(Math.toIntExact(n)).chars().filter(c -> c == 'a' + (n - 1) % 26).count()));
  }
}
