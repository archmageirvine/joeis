package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a209.A209637;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278542 a(n) = A046523(A209637(n)).
 * @author Gregory Morse
 */
public class A278542 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278542() {
    super(0, new A046523(), new A209637());
  }
}
