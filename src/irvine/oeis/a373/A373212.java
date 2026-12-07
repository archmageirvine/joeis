package irvine.oeis.a373;

import irvine.math.cr.CR;
import irvine.oeis.a023.A023117;

/**
 * A373212 Signature sequence of log(2).
 * @author Gregory Morse
 */
public class A373212 extends A023117 {

  /** Construct the sequence. */
  public A373212() {
    super(CR.TWO.log());
  }
}
