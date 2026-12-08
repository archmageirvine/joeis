package irvine.oeis.a330;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A330874 Sum of the smallest side lengths of all primitive Heronian triangles with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A330874 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A330874() {
    super(Selection.ALL, Measure.SHORT_SUM);
  }
}
