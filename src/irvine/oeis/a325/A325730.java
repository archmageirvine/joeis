package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325730 First term of n-th difference sequence of (floor(k*r)), r = sqrt(1/3), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325730 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325730() {
    super(1, new IrrationalBeattySequence(0, CR.ONE.divide(CR.valueOf(3)).sqrt()), 0);
    skip(1);
  }
}
