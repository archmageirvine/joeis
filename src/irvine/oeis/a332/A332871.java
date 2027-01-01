package irvine.oeis.a332;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A332871 Number of compositions of n whose run-lengths are not weakly increasing.
 * @author Gregory Morse
 */
public class A332871 extends Combiner {

  /** Construct the sequence. */
  public A332871() {
    super(0, new A011782(), new A332836(), SUBTRACT);
  }
}
