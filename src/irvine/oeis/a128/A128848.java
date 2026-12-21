package irvine.oeis.a128;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a001.A001359;
import irvine.oeis.a006.A006512;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128848 Numerators of the continued fraction convergents of the decimal concatenation of the twin prime pairs.
 * @author Gregory Morse
 */
public class A128848 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128848() {
    super(0, new InterleaveSequence(1, new A001359(), new A006512()), true, false);
  }
}
