package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325744 First term of n-th difference sequence of (floor(Pi*k/6)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325744 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325744() {
    super(1, new IrrationalBeattySequence(0, CR.PI.divide(CR.valueOf(6))), 0);
    skip(1);
  }
}
