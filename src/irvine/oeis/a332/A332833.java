package irvine.oeis.a332;

import irvine.oeis.Combiner;
import irvine.oeis.a011.A011782;

/**
 * A332833 Number of compositions of n whose run-lengths are neither weakly increasing nor weakly decreasing.
 * @author Gregory Morse
 */
public class A332833 extends Combiner {

  /** Construct the sequence. */
  public A332833() {
    super(0, new A011782(), new A332835(), SUBTRACT);
  }
}
