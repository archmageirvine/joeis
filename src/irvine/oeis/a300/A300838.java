package irvine.oeis.a300;

import irvine.oeis.DirectSequence;
import irvine.oeis.a003.A003188;
import irvine.oeis.a057.A057300;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A300838 Permutation of nonnegative integers: a(n) = A057300(A003188(n)).
 * @author Gregory Morse
 */
public class A300838 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A300838() {
    super(0, DirectSequence.create(new A057300()), new A003188());
  }
}
