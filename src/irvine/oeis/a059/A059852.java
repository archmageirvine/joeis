package irvine.oeis.a059;

import irvine.oeis.a008.A008777;

/**
 * A059852 Consider the English alphabet in Morse code (the International Morse radio telegraph code). Map a 'dit' to the digit one and a 'dah' to the digit 2, then express that ternary number in decimal.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A059852 extends A008777 {

  /** Construct the sequence. */
  public A059852() {
    super(3, 1, 2);
  }
}
