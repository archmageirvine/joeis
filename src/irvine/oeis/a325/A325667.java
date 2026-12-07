package irvine.oeis.a325;

import irvine.math.cr.CR;
import irvine.oeis.cons.IrrationalBeattySequence;
import irvine.oeis.transform.InverseBinomialTransformSequence;

/**
 * A325667 First term of n-th difference sequence of (floor(k*r)), r = -sqrt(3), k &gt;= 0.
 * @author Gregory Morse
 */
public class A325667 extends InverseBinomialTransformSequence {

  /** Construct the sequence. */
  public A325667() {
    super(1, new IrrationalBeattySequence(0, CR.valueOf(3).sqrt().negate()), 0);
    skip(1);
  }
}
