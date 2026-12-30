package irvine.oeis.a317;

import irvine.oeis.Combiner;
import irvine.oeis.a140.A140100;
import irvine.oeis.a140.A140102;

/**
 * A317192 A140100(n) - A140102(n).
 * @author Gregory Morse
 */
public class A317192 extends Combiner {

  /** Construct the sequence. */
  public A317192() {
    super(1, new A140100(), new A140102().skip(), SUBTRACT);
  }
}
