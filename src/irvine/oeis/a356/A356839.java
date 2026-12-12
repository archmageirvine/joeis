package irvine.oeis.a356;

import irvine.oeis.ConsecutiveBlockSumSequence;
import irvine.oeis.a005.A005132;

/**
 * A356839 a(n) = A005132(2*n) + A005132(2*n+1).
 * @author Gregory Morse
 */
public class A356839 extends ConsecutiveBlockSumSequence {

  /** Construct the sequence. */
  public A356839() {
    super(0, new A005132(), 2);
  }
}
