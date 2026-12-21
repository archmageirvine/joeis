package irvine.oeis.a152;

import irvine.oeis.a011.A011782;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A152251 Eigentriangle, row sums = A001519, odd-indexed Fibonacci numbers.
 * @author Gregory Morse
 */
public class A152251 extends Eigentriangle {

  /** Construct the sequence. */
  public A152251() {
    super(1, new A011782(), Input.COLUMN);
  }
}
