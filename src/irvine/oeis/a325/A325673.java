package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325673 First term of n-th difference sequence of (floor(k*r)), r = -sqrt(7), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325673 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325673() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(7).sqrt().negate()), 0);
    skip(1);
  }
}
