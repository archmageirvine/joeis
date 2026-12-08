package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334934 Largest possible odd side length of a primitive Heronian triangle with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334934 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334934() {
    super(Selection.ALL, Measure.ODD_MAX);
  }
}
