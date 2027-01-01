package irvine.oeis.a347;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a361.A361967;

/**
 * A347771 Unitary nontotient numbers: values not in range of unitary totient function uphi(n).
 * @author Gregory Morse
 */
public class A347771 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A347771() {
    super(1, 1, new A361967(), 0L);
  }
}
