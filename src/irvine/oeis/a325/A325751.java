package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325751 First term of n-th difference sequence of (floor(r*k)), r = log(2), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325751 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325751() {
    super(1, new IrrationalBeattySequence(0, CR.TWO.log()), 0);
    skip(1);
  }
}
