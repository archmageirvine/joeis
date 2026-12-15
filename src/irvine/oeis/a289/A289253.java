package irvine.oeis.a289;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A289253 Areas of integer-sided triangles whose area equals 7 times their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A289253 extends FiniteSequence {

  /** Construct the sequence. */
  public A289253() {
    super(1, FINITE, InradiusTriangles.areas(7));
  }
}
