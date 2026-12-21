package irvine.oeis.a152;

import irvine.oeis.a000.A000984;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A152229 Eigentriangle, row sums = A000984.
 * @author Gregory Morse
 */
public class A152229 extends Eigentriangle {

  /** Construct the sequence. */
  public A152229() {
    super(0, new A000984(), Input.SUMS);
  }
}
