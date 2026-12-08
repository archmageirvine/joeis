package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334928 Sum of the odd side lengths of all primitive Heronian triangles with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334928 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334928() {
    super(Selection.ALL, Measure.ODD_SUM);
  }
}
