package irvine.oeis.a278;

import irvine.oeis.a046.A046523;
import irvine.oeis.a276.A276573;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A278497 a(n) = Least number with the prime signature of A276573(n).
 * @author Gregory Morse
 */
public class A278497 extends DirectTransformSequence {

  /** Construct the sequence. */
  public A278497() {
    super(1, new A046523(), new A276573());
  }
}
