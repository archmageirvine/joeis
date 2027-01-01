package irvine.oeis.a350;

import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002202;

/**
 * A350321 Totient numbers k such that 14*k is a nontotient.
 * @author Gregory Morse
 */
public class A350321 extends FilterSequence {

  /** Construct the sequence. */
  public A350321() {
    super(1, new A002202(), k -> InverseEuler.inversePhi(k.multiply(14)).isEmpty());
  }
}
