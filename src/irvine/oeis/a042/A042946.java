package irvine.oeis.a042;

import irvine.oeis.ApollonianPacking;

/**
 * A042946 Frequency of occurrence of numbers appearing in A042944.
 * @author Gregory Morse
 */
public class A042946 extends ApollonianPacking {

  /** Construct the sequence. */
  public A042946() {
    super(0, Order.FREQUENCY, -1, 2, 2, 3);
  }
}
