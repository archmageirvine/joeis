package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334920 Sum of the even side lengths of all primitive Heronian triangles with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334920 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334920() {
    super(Selection.ALL, Measure.EVEN_SUM);
  }
}
