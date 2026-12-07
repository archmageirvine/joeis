package irvine.oeis.a194;

import irvine.oeis.NaturalInterspersion;
import irvine.oeis.a000.A000071;

/**
 * A194056 Natural interspersion of A000071(Fibonacci numbers minus 1), a rectangular array, by antidiagonals.
 * @author Gregory Morse
 */
public class A194056 extends NaturalInterspersion {

  /** Construct the sequence. */
  public A194056() {
    super(1, new A000071().skip(2), Mode.ARRAY);
  }
}
