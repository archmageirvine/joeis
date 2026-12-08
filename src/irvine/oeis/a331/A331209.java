package irvine.oeis.a331;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A331209 Largest possible area of a primitive Heronian triangle with perimeter A096468(n).
 * @author Gregory Morse
 */
public class A331209 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A331209() {
    super(Selection.ALL, Measure.AREA_MAX);
  }
}
