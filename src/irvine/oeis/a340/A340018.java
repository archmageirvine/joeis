package irvine.oeis.a340;

import irvine.oeis.SpanningMultisystems;

/**
 * A340018 MM-numbers of labeled graphs with half-loops covering an initial interval of positive integers, without isolated vertices.
 * @author Gregory Morse
 */
public class A340018 extends SpanningMultisystems {

  /** Construct the sequence. */
  public A340018() {
    super(true, true, k -> k == 1 || k == 2);
  }
}
