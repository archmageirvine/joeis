package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a089.A089026;

/**
 * A195184 Interspersion fractally induced by the prime marker sequence A089026.
 * @author Gregory Morse
 */
public class A195184 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195184() {
    super(new A089026(), Mode.ARRAY);
  }
}
