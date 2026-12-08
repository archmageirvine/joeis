package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325732 First term of n-th difference sequence of (floor(k*r)), r = sqrt(3/4), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325732 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325732() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(3).divide(CR.valueOf(4)).sqrt()), 0);
    skip(1);
  }
}
