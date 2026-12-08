package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325733 First term of n-th difference sequence of (floor(k*r)), r = 1/2 + sqrt(2), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325733 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325733() {
    super(1, new IrrationalBeattySequence(0, CR.ONE.divide(CR.TWO).add(CR.TWO.sqrt())), 0);
    skip(1);
  }
}
