package irvine.oeis.a382;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A382358
 * @author Gregory Morse
 */
public class A382358 extends JosephusTriangle {

  /** Construct the sequence. */
  public A382358() {
    super(k -> k == 1 ? 2 : 3);
  }
}
