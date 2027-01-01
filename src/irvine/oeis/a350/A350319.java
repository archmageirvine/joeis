package irvine.oeis.a350;

import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002202;

/**
 * A350319 Totient numbers k such that 9*k is a nontotient.
 * @author Gregory Morse
 */
public class A350319 extends FilterSequence {

  /** Construct the sequence. */
  public A350319() {
    super(1, new A002202(), k -> InverseEuler.inversePhi(k.multiply(9)).isEmpty());
  }
}
