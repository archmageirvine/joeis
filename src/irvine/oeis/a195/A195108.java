package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a004.A004736;

/**
 * A195108 Interspersion fractally induced by A004736.
 * @author Gregory Morse
 */
public class A195108 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195108() {
    super(new A004736(), Mode.ARRAY);
  }
}
