package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a209.A209636;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278541 a(n) = A046523(A209636(n)).
 * @author Gregory Morse
 */
public class A278541 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278541() {
    super(0, new A046523(), new A209636());
  }
}
