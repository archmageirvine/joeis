package irvine.oeis.a306;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A306991 Number of primitive Heronian isosceles triangles with perimeter A308222(n).
 * @author Gregory Morse
 */
public class A306991 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A306991() {
    super(Selection.ISOSCELES, Measure.COUNT);
  }
}
