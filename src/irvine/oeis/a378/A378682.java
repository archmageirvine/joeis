package irvine.oeis.a378;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A378682
 * @author Gregory Morse
 */
public class A378682 extends JosephusTriangle {

  /** Construct the sequence. */
  public A378682() {
    super(k -> k == 1 ? 1 : 2);
  }
}
