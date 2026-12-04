package irvine.oeis.a402;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a354.A354989;

/**
 * A402585 Numbers k such that gcd(k, A344005(k)) &gt; gcd(k, 1+A344005(k)), where A344005(n) is the smallest positive m such that n divides the oblong number m*(m+1).
 * positive m such that n divides the oblong number m*(m+1).
 * @author Gregory Morse
 */
public class A402585 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A402585() {
    super(1, 1, new A354989(), Z.ONE::equals);
  }
}
