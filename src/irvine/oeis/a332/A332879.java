package irvine.oeis.a332;

import irvine.oeis.FiniteSequence;
import irvine.oeis.InradiusTriangles;

/**
 * A332879 Areas of integer-sided triangles whose area equals 6 times their perimeter.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A332879 extends FiniteSequence {

  /** Construct the sequence. */
  public A332879() {
    super(1, FINITE, InradiusTriangles.areas(6));
  }
}
