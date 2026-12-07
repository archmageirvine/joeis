package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325748 First term of n-th difference sequence of (floor(k/e)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325748 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325748() {
    super(1, new IrrationalBeattySequence(0, CR.ONE.divide(CR.E)), 0);
    skip(1);
  }
}
