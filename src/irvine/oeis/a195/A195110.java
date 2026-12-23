package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.a002.A002260;

/**
 * A195110 Fractalization of the fractal sequence A002260. Interspersion fractally induced by A002260.
 * @author Gregory Morse
 */
public class A195110 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195110() {
    super(new A002260(), Mode.FRACTAL);
  }
}
