package irvine.oeis.a331;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A331263 Largest possible side length, b, of a primitive Heronian triangle with perimeter A096468(n), such that a &lt;= b &lt;= c.
 * &lt;= b &lt;= c.
 * @author Gregory Morse
 */
public class A331263 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A331263() {
    super(Selection.ALL, Measure.MIDDLE_MAX);
  }
}
