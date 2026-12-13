package irvine.oeis.a396;

import irvine.math.z.Z;
import irvine.oeis.ComplementSequence;

/**
 * A396685 Numbers k such that 2*k is not the range of A002322, the reduced totient function.
 * @author Gregory Morse
 */
public class A396685 extends ComplementSequence {

  /** Construct the sequence. */
  public A396685() {
    super(Z.ONE, new A396684());
  }
}
