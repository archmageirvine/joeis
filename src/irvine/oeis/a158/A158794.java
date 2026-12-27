package irvine.oeis.a158;

import irvine.oeis.a018.A018888;

/**
 * A158794 Multiples of 4 which are not the sum of seven nonnegative cubes.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A158794 extends A018888 {

  /** Construct the sequence. */
  public A158794() {
    super((n, k) -> n % 4 == 0 && k > 7);
  }
}
