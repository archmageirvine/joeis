package irvine.oeis.a182;

import irvine.oeis.ConsecutiveBlockSumSequence;
import irvine.oeis.a002.A002865;

/**
 * A182845 a(n) = A002865(2*n-1)+A002865(2*n).
 * @author Gregory Morse
 */
public class A182845 extends ConsecutiveBlockSumSequence {

  /** Construct the sequence. */
  public A182845() {
    super(1, new A002865().skip(1), 2);
  }
}
