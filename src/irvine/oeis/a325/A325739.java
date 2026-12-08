package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325739 First term of n-th difference sequence of (floor(Pi*k)), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325739 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325739() {
    super(1, new IrrationalBeattySequence(0, CR.PI), 0);
    skip(1);
  }
}
