package irvine.oeis.a098;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A098030 Areas of integer-sided triangles whose area equals their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A098030 extends FiniteSequence {

  /** Construct the sequence. */
  public A098030() {
    super(1, FINITE, InradiusTriangles.areas(1));
  }
}
