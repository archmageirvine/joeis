package irvine.oeis.a381;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A381049
 * @author Gregory Morse
 */
public class A381049 extends JosephusTriangle {

  /** Construct the sequence. */
  public A381049() {
    super(k -> 2 - (k + 1) % 2);
  }
}
