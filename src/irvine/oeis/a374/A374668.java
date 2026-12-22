package irvine.oeis.a374;

import irvine.oeis.a317.A317614;
import irvine.oeis.transform.HankelPermanentSequence;

/**
 * A374668 a(n) is the permanent of the n-th order Hankel matrix M whose generic element is given by M(i,j) = A317614(i+j-1) with i,j = 1, ..., n.
 * @author Gregory Morse
 */
public class A374668 extends HankelPermanentSequence {

  /** Construct the sequence. */
  public A374668() {
    super(new A317614());
  }
}
