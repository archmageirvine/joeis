package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325747 First term of n-th difference sequence of (floor(r*k)), r = (3+sqrt(5))/2, k &gt;= 0.
 * @author Gregory Morse
 */
public class A325747 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325747() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(3).add(CR.FIVE.sqrt()).divide(CR.TWO)), 0);
    skip(1);
  }
}
