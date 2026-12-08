package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a002.A002260;

/**
 * A195113 Fractalization of the fractal sequence obtained by deleting the second two terms of the fractal sequence A002260.
 * A002260.
 * @author Gregory Morse
 */
public class A195113 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195113() {
    super(new PrependSequence(1, new A002260().skip(3), 1), Mode.FRACTAL);
  }
}
