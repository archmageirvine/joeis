package irvine.oeis.a373;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A373214 Signature sequence of log(3).
 * @author Gregory Morse
 */
public class A373214 extends A023117 {

  /** Construct the sequence. */
  public A373214() {
    super(CR.valueOf(3).log());
  }
}
