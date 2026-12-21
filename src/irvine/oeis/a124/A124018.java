package irvine.oeis.a124;

import irvine.oeis.PrependSequence;
import irvine.oeis.a136.A136451;

/**
 * A124018 Triangle T(n,k) = A136451(n,k), except T(0,0)=2.
 * @author Gregory Morse
 */
public class A124018 extends PrependSequence {

  /** Construct the sequence. */
  public A124018() {
    super(0, new A136451().skip(), 2);
  }
}
