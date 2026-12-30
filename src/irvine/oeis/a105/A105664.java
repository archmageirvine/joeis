package irvine.oeis.a105;

import irvine.math.cr.CR;
import irvine.oeis.LambdaSequence;

/**
 * A105664 a(n) = abs(floor(n*tan(n))).
 * @author Gregory Morse
 */
public class A105664 extends LambdaSequence {

  /** Construct the sequence. */
  public A105664() {
    super(0, n -> CR.valueOf(n).tan().multiply(n).floor().abs());
  }
}
