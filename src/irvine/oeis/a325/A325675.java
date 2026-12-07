package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325675 First term of n-th difference sequence of (floor(k*r)), r = -sqrt(8), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325675 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325675() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(8).sqrt().negate()), 0);
    skip(1);
  }
}
