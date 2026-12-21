package irvine.oeis.a152;

import irvine.oeis.a002.A002426;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A152227 Eigentriangle, row sums = A002426.
 * @author Gregory Morse
 */
public class A152227 extends Eigentriangle {

  /** Construct the sequence. */
  public A152227() {
    super(1, new A002426().skip(1), Input.SUMS);
  }
}
