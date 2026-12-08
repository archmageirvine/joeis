package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325737 First term of n-th difference sequence of (floor(3e*k)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325737 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325737() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(3).multiply(CR.E)), 0);
    skip(1);
  }
}
