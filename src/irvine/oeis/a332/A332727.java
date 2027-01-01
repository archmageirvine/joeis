package irvine.oeis.a332;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A332727 Number of compositions of n whose run-lengths are not unimodal.
 * @author Gregory Morse
 */
public class A332727 extends Combiner {

  /** Construct the sequence. */
  public A332727() {
    super(0, new A011782(), new A332726(), SUBTRACT);
  }
}
