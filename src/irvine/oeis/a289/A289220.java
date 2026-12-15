package irvine.oeis.a289;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A289220 Areas of integer-sided triangles whose area equals 4 times their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A289220 extends FiniteSequence {

  /** Construct the sequence. */
  public A289220() {
    super(1, FINITE, InradiusTriangles.areas(4));
  }
}
