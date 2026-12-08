package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334018 Sum of the middle side lengths of all primitive Heronian triangles with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334018 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334018() {
    super(Selection.ALL, Measure.MIDDLE_SUM);
  }
}
