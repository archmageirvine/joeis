package irvine.oeis.a195;

import irvine.oeis.InsertionFractalSequence;
import irvine.oeis.PrependSequence;
import irvine.oeis.a002.A002260;

/**
 * A195114 Interspersion fractally induced by the fractal sequence obtained by deleting the second two terms of the fractal sequence A002260.
 * fractal sequence A002260.
 * @author Gregory Morse
 */
public class A195114 extends InsertionFractalSequence {

  /** Construct the sequence. */
  public A195114() {
    super(new PrependSequence(1, new A002260().skip(3), 1), Mode.ARRAY);
  }
}
