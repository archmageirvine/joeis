package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a002.A002260;

/**
 * A195111 Interspersion fractally induced by the fractal sequence A002260.
 * @author Gregory Morse
 */
public class A195111 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195111() {
    super(new A002260(), Mode.ARRAY);
  }
}
