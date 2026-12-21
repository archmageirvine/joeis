package irvine.oeis.a144;

import irvine.oeis.a000.A000142;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A144107 Eigentriangle, row sums = n!.
 * @author Gregory Morse
 */
public class A144107 extends Eigentriangle {

  /** Construct the sequence. */
  public A144107() {
    super(1, new A000142().skip(1), Input.SUMS);
  }
}
