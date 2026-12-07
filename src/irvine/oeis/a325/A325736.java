package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325736 First term of n-th difference sequence of (floor(2e*k)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325736 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325736() {
    super(1, new IrrationalBeattySequence(0, CR.TWO.multiply(CR.E)), 0);
    skip(1);
  }
}
