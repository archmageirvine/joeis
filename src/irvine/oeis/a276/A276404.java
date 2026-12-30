package irvine.oeis.a276;

import irvine.oeis.Combiner;
import irvine.oeis.a140.A140098;
import irvine.oeis.a140.A140100;

/**
 * A276404 a(n) = A140100(n) - A140098(n).
 * @author Gregory Morse
 */
public class A276404 extends Combiner {

  /** Construct the sequence. */
  public A276404() {
    super(1, new A140100(), new A140098(), SUBTRACT);
  }
}
