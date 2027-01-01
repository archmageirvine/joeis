package irvine.oeis.a305;

import irvine.math.cr.CR;

/**
 * A305210 Decimal expansion of the imaginary part of continued exponential (i/Pi).
 * @author Gregory Morse
 */
public class A305210 extends A305200 {

  /** Construct the sequence. */
  public A305210() {
    super(CR.PI.inverse(), true);
  }
}
