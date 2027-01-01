package irvine.oeis.a348;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;
import irvine.oeis.a344.A344604;

/**
 * A348377 Number of non-alternating compositions of n, excluding twins (x,x).
 * @author Gregory Morse
 */
public class A348377 extends Combiner {

  /** Construct the sequence. */
  public A348377() {
    super(0, new A011782(), new A344604(), SUBTRACT);
  }
}
