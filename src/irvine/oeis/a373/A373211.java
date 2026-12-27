package irvine.oeis.a373;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A373211 Signature sequence of Pi^2.
 * @author Gregory Morse
 */
public class A373211 extends A023117 {

  /** Construct the sequence. */
  public A373211() {
    super(CR.PI.square());
  }
}
