package irvine.oeis.a381;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A381623
 * @author Gregory Morse
 */
public class A381623 extends JosephusTriangle {

  /** Construct the sequence. */
  public A381623() {
    super(k -> k == 1 ? 1 : 3);
  }
}
