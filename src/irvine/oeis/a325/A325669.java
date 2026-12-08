package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325669 First term of n-th difference sequence of (floor(k*r)), r = -sqrt(5), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325669 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325669() {
    super(1, new IrrationalBeattySequence(0, CR.FIVE.sqrt().negate()), 0);
    skip(1);
  }
}
