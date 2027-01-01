package irvine.oeis.a309;

import irvine.oeis.InverseSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a226.A226898;

/**
 * A309278 Index of first occurrence of n in the Erd\u00f6s-Hooley Delta function A226898, with a(0)=0.
 * @author Gregory Morse
 */
public class A309278 extends PrependSequence {

  /** Construct the sequence. */
  public A309278() {
    super(0, new InverseSequence(1, new A226898()), 0);
  }
}
