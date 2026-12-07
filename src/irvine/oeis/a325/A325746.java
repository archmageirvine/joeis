package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325746 First term of n-th difference sequence of (floor(r*k)), r = -(1+sqrt(5))/2, k &gt;= 0.
 * @author Gregory Morse
 */
public class A325746 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325746() {
    super(1, new IrrationalBeattySequence(0, CR.ONE.add(CR.FIVE.sqrt()).negate().divide(CR.TWO)), 0);
    skip(1);
  }
}
