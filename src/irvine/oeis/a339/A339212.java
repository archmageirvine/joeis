package irvine.oeis.a339;

import irvine.oeis.a112.A112310;

/**
 * A339212 Dual-Zeckendorf self numbers: numbers not of the form k + A112310(k).
 * @author Gregory Morse
 */
public class A339212 extends A339211 {

  /** Construct the sequence. */
  public A339212() {
    super(new A112310());
  }
}
