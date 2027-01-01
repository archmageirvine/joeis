package irvine.oeis.a275;

import irvine.oeis.Combiner;

/**
 * A275892 a(n) = A275890(n) - A275891(n).
 * @author Gregory Morse
 */
public class A275892 extends Combiner {

  /** Construct the sequence. */
  public A275892() {
    super(1, new A275890(), new A275891(), SUBTRACT);
  }
}
