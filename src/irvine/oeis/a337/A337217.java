package irvine.oeis.a337;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a094.A094739;

/**
 * A337217 One half of the even numbers of A094739.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A337217 extends FiniteSequence {

  /** Construct the sequence. */
  public A337217() {
    super(1, FINITE, new int[0]);
    final A094739 seq = new A094739();
    Z n;
    while ((n = seq.next()) != null) {
      if (n.isEven()) {
        add(n.divide2());
      }
    }
  }
}
