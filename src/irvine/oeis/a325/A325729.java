package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325729 First term of n-th difference sequence of (floor(k*r)), r = sqrt(1/2), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325729 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325729() {
    super(1, new IrrationalBeattySequence(0, CR.ONE.divide(CR.TWO).sqrt()), 0);
    skip(1);
  }
}
