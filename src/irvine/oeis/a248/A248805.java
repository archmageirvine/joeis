package irvine.oeis.a248;

import irvine.oeis.Combiner;
import irvine.oeis.a074.A074292;
import irvine.oeis.a156.A156257;

/**
 * A248805 The difference A156257(n)-A074292(n).
 * @author Gregory Morse
 */
public class A248805 extends Combiner {

  /** Construct the sequence. */
  public A248805() {
    super(1, new A156257(), new A074292(), SUBTRACT);
  }
}
