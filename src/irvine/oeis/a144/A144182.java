package irvine.oeis.a144;

import irvine.oeis.triangle.Eigentriangle;

/**
 * A144182 Eigentriangle, row sums = A144181.
 * @author Gregory Morse
 */
public class A144182 extends Eigentriangle {

  /** Construct the sequence. */
  public A144182() {
    super(0, new A144181(), Input.SUMS);
  }
}
