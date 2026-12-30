package irvine.oeis.a274;

import irvine.oeis.a308.A308201;

/**
 * A274630 Square array T(n,k) (n&gt;=1, k&gt;=1) read by antidiagonals upwards in which the number entered in a square is the smallest positive number that is different from the numbers already filled in that are queens' or knights' moves away from that square.
 * @author Gregory Morse
 */
public class A274630 extends A308201 {

  /** Construct the sequence. */
  public A274630() {
    super(1, Section.ALL);
  }
}
