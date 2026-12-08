package irvine.oeis.a298;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A298614 Number of primitive Heronian triangles with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A298614 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A298614() {
    super(Selection.ALL, Measure.COUNT);
  }
}
