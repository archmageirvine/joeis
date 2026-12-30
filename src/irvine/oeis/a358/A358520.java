package irvine.oeis.a358;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A358520 Nearest integer to n/sin(n).
 * @author Gregory Morse
 */
public class A358520 extends LambdaSequence {

  /** Construct the sequence. */
  public A358520() {
    super(1, n -> CR.valueOf(n).divide(CR.valueOf(n).sin()).round());
  }
}
