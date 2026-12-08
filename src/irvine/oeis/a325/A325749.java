package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325749 First term of n-th difference sequence of (floor(e*k/(e-1))), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325749 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325749() {
    super(1, new IrrationalBeattySequence(0, CR.E.divide(CR.E.subtract(CR.ONE))), 0);
    skip(1);
  }
}
