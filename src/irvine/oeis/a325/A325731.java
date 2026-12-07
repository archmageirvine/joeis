package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325731 First term of n-th difference sequence of (floor(k*r)), r = sqrt(2/3), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325731 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325731() {
    super(1, new IrrationalBeattySequence(0, CR.TWO.divide(CR.valueOf(3)).sqrt()), 0);
    skip(1);
  }
}
