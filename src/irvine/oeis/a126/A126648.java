package irvine.oeis.a126;

import irvine.oeis.a033.A033812;

/**
 * A126648 A 3 X 3 magic square with magic sum 123 and entries congruent to 1 (mod 10): equals 10*A033812 - 9.
 * @author Georg Fischer, Gregory Morse
 */
public class A126648 extends A033812 {

  /** Construct the sequence. */
  public A126648() {
    super(41, 30, 10);
  }
}
