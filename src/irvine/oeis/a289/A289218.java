package irvine.oeis.a289;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A289218 Areas of integer-sided triangles whose area equals twice their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A289218 extends FiniteSequence {

  /** Construct the sequence. */
  public A289218() {
    super(1, FINITE, InradiusTriangles.areas(2));
  }
}
