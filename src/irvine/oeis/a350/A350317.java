package irvine.oeis.a350;

import irvine.math.z.InverseEuler;
import irvine.oeis.FilterSequence;
import irvine.oeis.a002.A002202;

/**
 * A350317 Totient numbers k such that 5*k is a nontotient.
 * @author Gregory Morse
 */
public class A350317 extends FilterSequence {

  /** Construct the sequence. */
  public A350317() {
    super(1, new A002202(), k -> InverseEuler.inversePhi(k.multiply(5)).isEmpty());
  }
}
