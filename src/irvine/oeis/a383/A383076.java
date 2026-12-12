package irvine.oeis.a383;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A383076
 * @author Gregory Morse
 */
public class A383076 extends JosephusTriangle {

  /** Construct the sequence. */
  public A383076() {
    super(k -> 1 + (k + 1) % 2);
  }
}
