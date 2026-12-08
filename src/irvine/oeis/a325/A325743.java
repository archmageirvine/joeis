package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325743 First term of n-th difference sequence of (floor(Pi*k/4)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325743 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325743() {
    super(1, new IrrationalBeattySequence(0, CR.PI.divide(CR.valueOf(4))), 0);
    skip(1);
  }
}
