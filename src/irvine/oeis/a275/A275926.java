package irvine.oeis.a275;

import irvine.oeis.Combiner;
import irvine.oeis.a140.A140099;
import irvine.oeis.a140.A140101;

/**
 * A275926 a(n) = A140099(n) - A140101(n).
 * @author Gregory Morse
 */
public class A275926 extends Combiner {

  /** Construct the sequence. */
  public A275926() {
    super(1, new A140099(), new A140101().skip(), SUBTRACT);
  }
}
