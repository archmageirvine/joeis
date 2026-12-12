package irvine.oeis.a340;

import irvine.oeis.a106.A106349;
import irvine.oeis.closure.DistinctMultiplicativeClosureSequence;

/**
 * A340020 MM-numbers of labeled graphs with loops, without isolated vertices.
 * @author Gregory Morse
 */
public class A340020 extends DistinctMultiplicativeClosureSequence {

  /** Construct the sequence. */
  public A340020() {
    super(1, new A106349());
  }
}
