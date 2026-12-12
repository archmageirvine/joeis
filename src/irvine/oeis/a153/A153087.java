package irvine.oeis.a153;

import irvine.oeis.ConsecutiveBlockSumSequence;
import irvine.oeis.a051.A051717;

/**
 * A153087 a(n) = A051717(3n) + A051717(3n+1) + A051717(3n+2).
 * @author Gregory Morse
 */
public class A153087 extends ConsecutiveBlockSumSequence {

  /** Construct the sequence. */
  public A153087() {
    super(0, new A051717(), 3);
  }
}
