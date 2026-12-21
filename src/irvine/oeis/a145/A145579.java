package irvine.oeis.a145;

import irvine.oeis.a001.A001590;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A145579 Eigentriangle, row sums = A001590.
 * @author Gregory Morse
 */
public class A145579 extends Eigentriangle {

  /** Construct the sequence. */
  public A145579() {
    super(3, new A001590().skip(3), Input.SUMS);
  }
}
