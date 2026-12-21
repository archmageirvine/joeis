package irvine.oeis.a145;

import irvine.oeis.a000.A000931;
import irvine.oeis.triangle.Eigentriangle;

/**
 * A145462 Eigentriangle, row sums = the Padovan sequence, A000931.
 * @author Gregory Morse
 */
public class A145462 extends Eigentriangle {

  /** Construct the sequence. */
  public A145462() {
    super(6, new A000931().skip(7), Input.SUMS);
  }
}
