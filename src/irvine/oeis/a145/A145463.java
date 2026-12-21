package irvine.oeis.a145;

import irvine.oeis.a084.A084509;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A145463 Eigentriangle, row sums = A084509.
 * @author Gregory Morse
 */
public class A145463 extends Eigentriangle {

  /** Construct the sequence. */
  public A145463() {
    super(1, new A084509().skip(1), Input.SUMS);
  }
}
