package irvine.oeis.a152;

import irvine.oeis.a001.A001850;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A152250 Eigentriangle, row sums = A001850, the Delannoy numbers.
 * @author Gregory Morse
 */
public class A152250 extends Eigentriangle {

  /** Construct the sequence. */
  public A152250() {
    super(0, new A001850(), Input.SUMS);
  }
}
