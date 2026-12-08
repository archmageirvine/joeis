package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325668 First term of n-th difference sequence of (floor(k*r)), r = sqrt(5), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325668 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325668() {
    super(1, new IrrationalBeattySequence(0, CR.FIVE.sqrt()), 0);
    skip(1);
  }
}
