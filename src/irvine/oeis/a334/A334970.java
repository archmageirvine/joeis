package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334970 Sum of the values of the "shortest + middle - longest" side lengths of all primitive Heronian triangles with perimeter A096468(n).
 * with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334970 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334970() {
    super(Selection.ALL, Measure.TRIANGLE_GAP_SUM);
  }
}
