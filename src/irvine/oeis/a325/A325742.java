package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325742 First term of n-th difference sequence of (floor(Pi*k/3)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325742 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325742() {
    super(1, new IrrationalBeattySequence(0, CR.PI.divide(CR.valueOf(3))), 0);
    skip(1);
  }
}
