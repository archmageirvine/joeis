package irvine.oeis.a368;

import irvine.oeis.a059.A059450;
import irvine.oeis.triangle.TriangleAntidiagonalSumSequence;

/**
 * A368773 Antidiagonal sums of A059450.
 * @author Gregory Morse
 */
public class A368773 extends TriangleAntidiagonalSumSequence {

  /** Construct the sequence. */
  public A368773() {
    super(0, new A059450());
  }
}
