package irvine.oeis.a128;

import irvine.oeis.InterleaveSequence;
import irvine.oeis.a001.A001359;
import irvine.oeis.a006.A006512;
import irvine.oeis.cons.ConcatenationConvergents;

/**
 * A128849 Denominators of the continued fraction convergents of the decimal concatenation of the twin prime pairs.
 * @author Gregory Morse
 */
public class A128849 extends ConcatenationConvergents {

  /** Construct the sequence. */
  public A128849() {
    super(0, new InterleaveSequence(1, new A001359(), new A006512()), false, false);
  }
}
