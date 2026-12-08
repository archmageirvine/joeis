package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325666 First term of n-th difference sequence of (floor(k*r)), r = sqrt(3), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325666 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325666() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(3).sqrt()), 0);
    skip(1);
  }
}
