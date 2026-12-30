package irvine.oeis.a399;

import irvine.oeis.a107.A107711;
import irvine.oeis.triangle.RowProductSequence;

/**
 * A399318 Row products of the triangle A107711.
 * @author Gregory Morse
 */
public class A399318 extends RowProductSequence {

  /** Construct the sequence. */
  public A399318() {
    super(0, new A107711());
  }
}
