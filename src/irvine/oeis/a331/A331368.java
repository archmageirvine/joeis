package irvine.oeis.a331;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A331368 Number of primitive Heronian triangles with mutually distinct side lengths and perimeter A331367(n).
 * @author Gregory Morse
 */
public class A331368 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A331368() {
    super(Selection.DISTINCT, Measure.COUNT);
  }
}
