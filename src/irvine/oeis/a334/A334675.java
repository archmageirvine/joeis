package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334675 Number of nonprimitive Heronian triangles with mutually distinct side lengths and perimeter A334674(n).
 * @author Gregory Morse
 */
public class A334675 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334675() {
    super(Selection.SCALED_DISTINCT, Measure.COUNT);
  }
}
