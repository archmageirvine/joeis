package irvine.oeis.a331;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A331264 Largest possible side length, c, of a primitive Heronian triangle with perimeter A096468(n), such that a &lt;= b &lt;= c.
 * &lt;= b &lt;= c.
 * @author Gregory Morse
 */
public class A331264 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A331264() {
    super(Selection.ALL, Measure.LONG_MAX);
  }
}
