package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a000.A000045;

/**
 * A194030 Natural interspersion of the Fibonacci sequence (1,2,3,5,8,...), a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194030 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194030() {
    super(1, new A000045().skip(2), Mode.ARRAY);
  }
}
