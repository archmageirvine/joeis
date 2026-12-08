package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325740 First term of n-th difference sequence of (floor(2*Pi*k)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325740 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325740() {
    super(1, new IrrationalBeattySequence(0, CR.TWO.multiply(CR.PI)), 0);
    skip(1);
  }
}
