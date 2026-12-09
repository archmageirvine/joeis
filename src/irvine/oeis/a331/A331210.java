package irvine.oeis.a331;

import irvine.oeis.HeronianPerimeterSequence;

/**
 * A331210 Largest possible side length, a, of a primitive Heronian triangle with perimeter A096468(n), such that a &lt;= b &lt;= c.
 * &lt;= b &lt;= c.
 * @author Gregory Morse
 */
public class A331210 extends HeronianPerimeterSequence {

  /** Construct the sequence. */
  public A331210() {
    super(Selection.ALL, Measure.SHORT_MAX);
  }
}
