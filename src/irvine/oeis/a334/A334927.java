package irvine.oeis.a334;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A334927 Largest possible even side length of a primitive Heronian triangle with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A334927 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A334927() {
    super(Selection.ALL, Measure.EVEN_MAX);
  }
}
