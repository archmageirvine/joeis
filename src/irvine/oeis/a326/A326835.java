package irvine.oeis.a326;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a402.A402595;

/**
 * A326835 Numbers whose divisors have distinct values of the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A326835 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A326835() {
    super(1, 1, new A402595(), 1);
  }
}
