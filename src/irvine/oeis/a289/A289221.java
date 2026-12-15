package irvine.oeis.a289;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A289221 Areas of integer-sided triangles whose area equals 5 times their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A289221 extends FiniteSequence {

  /** Construct the sequence. */
  public A289221() {
    super(1, FINITE, InradiusTriangles.areas(5));
  }
}
