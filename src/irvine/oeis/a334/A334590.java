package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334590 Number of nonprimitive Heronian triangles with perimeter A334589(n).
 * @author Gregory Morse
 */
public class A334590 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334590() {
    super(Selection.SCALED, Measure.COUNT);
  }
}
