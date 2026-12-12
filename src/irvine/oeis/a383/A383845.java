package irvine.oeis.a383;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A383845
 * @author Gregory Morse
 */
public class A383845 extends JosephusTriangle {

  /** Construct the sequence. */
  public A383845() {
    super(k -> k == 1 ? 1 : 1 + k % 2);
  }
}
