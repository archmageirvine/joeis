package irvine.oeis.a386;

import irvine.oeis.triangle.JosephusTriangle;

/**
 * A386641
 * @author Gregory Morse
 */
public class A386641 extends JosephusTriangle {

  /** Construct the sequence. */
  public A386641() {
    super(k -> (long) k + 1);
  }
}
