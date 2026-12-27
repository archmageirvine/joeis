package irvine.oeis.a086;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086084 A086070 in binary.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086084 extends FiniteSequence {

  /** Construct the sequence. */
  public A086084() {
    super(1, FINITE, new Z[0]);
    final A086070 seq = new A086070();
    Z t;
    while ((t = seq.next()) != null) {
      add(new Z(t.toString(2)));
    }
  }
}
