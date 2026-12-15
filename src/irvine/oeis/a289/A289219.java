package irvine.oeis.a289;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A289219 Areas of integer-sided triangles whose area equals 3 times their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A289219 extends FiniteSequence {

  /** Construct the sequence. */
  public A289219() {
    super(1, FINITE, InradiusTriangles.areas(3));
  }
}
