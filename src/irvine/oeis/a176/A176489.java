package irvine.oeis.a176;

import irvine.oeis.Combiner;

/**
 * A176489 Triangle T(n,k) = A176487(n,k)+A176488(n,k)-1 read by rows 0&lt;=k&lt;=n.
 * @author Gregory Morse
 */
public class A176489 extends Combiner {

  /** Construct the sequence. */
  public A176489() {
    super(0, new A176487(), new A176488(), (x, y) -> x.add(y).subtract(1));
  }
}
