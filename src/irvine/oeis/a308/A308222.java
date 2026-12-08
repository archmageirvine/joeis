package irvine.oeis.a308;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A308222 Numbers that are the perimeter of a primitive Heronian isosceles triangle.
 * @author Gregory Morse
 */
public class A308222 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A308222() {
    super(Selection.ISOSCELES, Measure.PERIMETER);
  }
}
