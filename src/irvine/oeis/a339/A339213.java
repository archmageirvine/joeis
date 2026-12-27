package irvine.oeis.a339;

import irvine.oeis.a055.A055778;

/**
 * A339213 Phi-base self numbers: positive numbers not of the form k + A055778(k).
 * @author Gregory Morse
 */
public class A339213 extends A339211 {

  /** Construct the sequence. */
  public A339213() {
    super(new A055778());
  }
}
