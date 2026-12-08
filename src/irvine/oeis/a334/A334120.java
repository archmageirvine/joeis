package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334120 Sum of the largest side lengths of all primitive Heronian triangles with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334120 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334120() {
    super(Selection.ALL, Measure.LONG_SUM);
  }
}
