package irvine.oeis.a098;

import irvine.oeis.a097.A097883;
import irvine.oeis.triangle.RowSumSequence;

/**
 * A098404 Row sums of the triangle A097883.
 * @author Gregory Morse
 */
public class A098404 extends RowSumSequence {

  /** Construct the sequence. */
  public A098404() {
    super(1, new A097883());
  }
}
