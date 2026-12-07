package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325738 First term of n-th difference sequence of (floor(e*k/2)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325738 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325738() {
    super(1, new IrrationalBeattySequence(0, CR.E.divide(CR.TWO)), 0);
    skip(1);
  }
}
