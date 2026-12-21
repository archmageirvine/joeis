package irvine.oeis.a087;

import irvine.oeis.FilterSequence;
import irvine.oeis.a055.A055729;

/**
 * A087865 Prime numbers of the form primepi(3^m), for some integer m.
 * @author Sean A. Irvine
 */
public class A087865 extends FilterSequence {

  /** Construct the sequence. */
  public A087865() {
    super(1, new A055729(), PRIME);
  }
}
