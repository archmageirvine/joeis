package irvine.oeis.a345;

import irvine.oeis.a344.A344005;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A345988 Smallest oblong number m*(m+1) that is divisible by n.
 * @author Gregory Morse
 */
public class A345988 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A345988() {
    super(1, new A344005(), v -> v.multiply(v.add(1)));
  }
}
